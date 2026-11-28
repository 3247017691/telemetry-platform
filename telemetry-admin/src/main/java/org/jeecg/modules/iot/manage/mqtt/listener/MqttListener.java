package org.jeecg.modules.iot.manage.mqtt.listener;

import cn.hutool.core.thread.ExecutorBuilder;
import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import org.jeecg.modules.iot.base.config.MqttConfig;
import org.jeecg.modules.iot.base.mqtt.constant.EnableEnum;
import org.jeecg.modules.iot.base.mqtt.exception.BusiException;
import org.jeecg.modules.iot.base.mqtt.report.ReportDataDTO;
import lombok.extern.slf4j.Slf4j;
import org.eclipse.paho.mqttv5.common.MqttMessage;
import org.jeecg.modules.iot.manage.constant.ModelTypeEnum;
import org.jeecg.modules.iot.manage.entity.IotDevice;
import org.jeecg.modules.iot.manage.mapper.IotDeviceMapper;
import org.jeecg.modules.iot.manage.mqtt.processor.ReportDataProcessor;
import org.jeecg.modules.iot.manage.service.CacheService;
import org.jeecg.modules.iot.manage.service.IIotProductModelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

/**
 * mqttMessagelisteningdevice
 *
 * @author muht
 * @create 2025/4/21 15:19
 */
@Slf4j
@Component
public class MqttListener {




    private static final ExecutorService executor =
            ExecutorBuilder.create()
                    .setCorePoolSize(10)
                    .setMaxPoolSize(20)
                    .setKeepAliveTime(30, TimeUnit.SECONDS)
                    .build();
    @Autowired
    private MqttConfig mqttConfig;
    @Autowired
    private IotDeviceMapper iotDeviceMapper;
    @Autowired
    private IIotProductModelService iotProductModelService;
    @Autowired
    private ReportDataProcessor reportDataProcessor;
    @Autowired
    private CacheService cacheService;

    public void dispatchThread(String topic, MqttMessage mqttMessage) {
        executor.submit(() -> listen(topic, mqttMessage));
    }







    public void listen(String topic, MqttMessage mqttMessage) {
        log.info("Copy that.mqttThenews is thatbrokerUri={}, topic={}, mqttMessage={}", mqttConfig.getBrokerUri(), topic, mqttMessage.toString());
 
        ReportDataDTO reportData = this.parseMessage(topic, mqttMessage);
 
        final IotDevice deviceCache = cacheService.getDevice(reportData.getDeviceCode());
        if (deviceCache == null || EnableEnum.NO.getValue().equals(deviceCache.getIsEnable())) {
            log.error("Thereport is that theequipment is notregisteredorbanned, and that theequipment is notregisteredorbanned.device_code={}", reportData.getDeviceCode());
            return;
        }
        reportData.setProductCode(deviceCache.getProductCode());

 
        reportDataProcessor.deviceOnline(deviceCache, reportData);

 
        Set<String> modelCodes = this.getAndCheckFieldModels(reportData);

 
        reportDataProcessor.processDeviceReport(modelCodes, reportData);
    }







    private ReportDataDTO parseMessage(String topic, MqttMessage mqttMessage) {
        JSONObject reportMsg = JSON.parseObject(mqttMessage.toString());

        ReportDataDTO reportDataDTO = new ReportDataDTO();
        reportDataDTO.setDeviceName(reportMsg.getString("deviceName"));
        reportDataDTO.setDeviceCode(reportMsg.getString("deviceCode"));
        reportDataDTO.setIp(reportMsg.getString("ip"));
        reportDataDTO.setTopic(topic);
        reportDataDTO.setReportTime(LocalDateTime.now());
 
        reportDataDTO.setData(reportMsg.get("data"));

        return reportDataDTO;
    }







    private Set<String> getAndCheckFieldModels(ReportDataDTO reportData) {
        Map<String, String> modelCodesMap = cacheService.getModelCodesByProductCode(reportData.getProductCode());
        log.info("Query to theproduct({})Thelist ofsubmersiblemodelcodes is{}", reportData.getProductCode(), modelCodesMap);
        Set<String> fieldModelCodes = modelCodesMap.entrySet().stream()
 
                .filter(e -> ModelTypeEnum.FIELD.getType().equals(e.getValue()))
                .map(Map.Entry::getKey)
                .collect(Collectors.toSet());

        if (CollectionUtils.isEmpty(fieldModelCodes)) {
            throw new BusiException("Noattributemodelconfigured toprocessreporteddata,productCode=" + reportData.getProductCode());
        }

        return fieldModelCodes;
    }
}
