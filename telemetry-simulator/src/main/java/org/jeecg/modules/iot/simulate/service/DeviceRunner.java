package org.jeecg.modules.iot.simulate.service;

import com.alibaba.fastjson2.JSON;
import jakarta.annotation.Resource;
import org.jeecg.modules.iot.simulate.base.DeviceMqttClient;
import org.jeecg.modules.iot.simulate.base.SamplesRuleEnum;
import org.jeecg.modules.iot.simulate.config.DeviceInfosProps;
import org.jeecg.modules.iot.simulate.dto.ReportMsg;
import lombok.extern.slf4j.Slf4j;
import org.eclipse.paho.mqttv5.common.MqttMessage;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.util.Random;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

/**
 * DeviceManager
 *
 * @author muht
 * @date 2025/4/19 15:45
 */
@Slf4j
@Component
public class DeviceRunner implements ApplicationRunner {

    private static final Random RANDOM = new Random();



    private static final ThreadPoolExecutor clientExecutors = new ThreadPoolExecutor(
            20,
            20,
            10,
            TimeUnit.SECONDS,
            new ArrayBlockingQueue<>(10),
            new ThreadPoolExecutor.AbortPolicy()
    );
    @Resource
    private DeviceMqttClientFactory deviceMqttClientFactory;
    @Resource
    private DeviceInfosProps deviceInfosProps;






    @Override
    public void run(ApplicationArguments args) throws Exception {
 
        deviceMqttClientFactory.initDeviceClients();

 
        ConcurrentHashMap<String, DeviceMqttClient> deviceClientMap = DeviceMqttClientFactory.deviceClientMap;
        log.info("Deviceendactivated,deviceidList={}", deviceClientMap.keySet().stream().collect(Collectors.toList()));
        log.info("Startreportingdata......");

        for (DeviceMqttClient deviceClient : deviceClientMap.values()) {
 
            clientExecutors.submit(() -> {
                SamplesRuleEnum samplesRule = deviceClient.getSamplesRule();
                log.info("Equipment{}, Samplerulesused{}", deviceClient.getDeviceName(), samplesRule);
 
                for (int round = 0;; round++) {
                    ReportMsg reportMsg = new ReportMsg();
                    reportMsg.setDeviceCode(deviceClient.getDeviceCode());
                    reportMsg.setIp(deviceClient.getIp());
                    reportMsg.setDeviceName(deviceClient.getDeviceName());
                    reportMsg.setPubTopic(deviceClient.getPubTopic());
 
                    Object sampleData = samplesRule.getRule().getSample(deviceClient.getSamples(), round);
                    reportMsg.setData(sampleData);

                    MqttMessage mqttMsg = new MqttMessage(
                            JSON.toJSON(reportMsg).toString().getBytes(StandardCharsets.UTF_8));
                    mqttMsg.setQos(1);
                    mqttMsg.setRetained(true);

                    try {
 
                        deviceClient.publish(deviceClient.getPubTopic(), mqttMsg);
                        log.info("deviceCode={} Report. msg={}", deviceClient.getDeviceCode(), mqttMsg);
                    } catch (Exception e) {
                        log.error("Timed toreportunusualdata!", e);
                    }

 
                    TimeUnit.SECONDS.sleep(deviceClient.getInterval());
                }
            });
        }
    }
}
