package org.jeecg.modules.iot.simulate.service;

import jakarta.annotation.Resource;
import org.jeecg.modules.iot.simulate.base.DeviceMqttClient;
import org.jeecg.modules.iot.simulate.base.SamplesRuleEnum;
import org.jeecg.modules.iot.simulate.config.DeviceInfosProps;
import org.jeecg.modules.iot.simulate.util.IpUtils;
import lombok.extern.slf4j.Slf4j;
import org.eclipse.paho.mqttv5.client.MqttConnectionOptions;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

/**
 * Equipmentclientloadingplant
 *
 * @author muht
 * @date 2025/4/19 16:47
 */
@Slf4j
@Component
public class DeviceMqttClientFactory {




    public static final ConcurrentHashMap<String, DeviceMqttClient> deviceClientMap = new ConcurrentHashMap();

    @Resource
    private DeviceInfosProps deviceInfosProps;






    public void initDeviceClients() throws Exception {
        List<DeviceInfosProps.Device> deviceProps = deviceInfosProps.getDevices().stream()
                .filter(d -> d.isEnable())
                .collect(Collectors.toList());
        log.info("Startinitializingdeviceend mqtt client, EquipmentIDList={}", Optional.ofNullable(deviceProps).orElse(new ArrayList<>()).stream()
                .map(d -> d.getDeviceCode()).collect(Collectors.toList()));
        if (CollectionUtils.isEmpty(deviceProps)) {
            throw new Exception("Nodeviceinformationconfigured,initializeend ofdevice mqtt client Unusual");
        }

        for (DeviceInfosProps.Device deviceProp : deviceProps) {
            try {
                DeviceMqttClient deviceMqttClient = new DeviceMqttClient(deviceInfosProps.getBrokerUri(), deviceProp.getDeviceCode());
 
                deviceMqttClient.setDeviceName(deviceProp.getDeviceName());
                deviceMqttClient.setDeviceCode(deviceProp.getDeviceCode());
 
                deviceMqttClient.setInterval(Optional.ofNullable(deviceProp.getReportInterval()).orElse(deviceInfosProps.getReportInterval()));
                deviceMqttClient.setPubTopic(deviceInfosProps.getPubTopic());
                deviceMqttClient.setIp(IpUtils.getLocalIPs().get(0));
                deviceMqttClient.setSamples(deviceProp.getSamples());
 
                deviceMqttClient.setSamplesRule(SamplesRuleEnum.getSamplesRule(deviceProp.getSamplesRule()));

 
                MqttConnectionOptions options = new MqttConnectionOptions();
                options.setAutomaticReconnect(true);
                if(deviceProp.getPassword() != null){
                    options.setPassword(deviceProp.getPassword().getBytes());
                }

 
                deviceMqttClient.connect(options);
 
                String pubTopic = Optional.ofNullable(deviceProp.getSubTopic()).orElse(deviceInfosProps.getSubTopic());
                deviceMqttClient.subscribe(pubTopic, 1);

 
                deviceClientMap.put(deviceProp.getDeviceCode(), deviceMqttClient);
            } catch (Exception e) {
                log.error("CreateDeviceClientAbnormal!deviceCode={}", deviceProp.getDeviceCode(), e);
            }
        }
    }
}
