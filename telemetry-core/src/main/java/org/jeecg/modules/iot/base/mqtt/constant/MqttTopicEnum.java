package org.jeecg.modules.iot.base.mqtt.constant;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * mqtt ThemeList
 *
 * @author itcast
 * @create 2025/4/21 14:14
 **/
@Getter
@AllArgsConstructor
public enum MqttTopicEnum {
    DEVICE_REPORT("wms/iot/report", MqttClientType.SERVER, "Equipmentreporting"),
    ;




    private String topic;



    private MqttClientType subscriber;



    private String desc;

    public static List<MqttTopicEnum> getBySubscriber(MqttClientType subscriber) {
        return Arrays.stream(values())
                .filter(v -> subscriber.equals(v.getSubscriber()))
                .collect(Collectors.toList());

    }
}
