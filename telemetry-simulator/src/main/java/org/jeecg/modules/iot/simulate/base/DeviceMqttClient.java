package org.jeecg.modules.iot.simulate.base;

import com.alibaba.fastjson2.JSONObject;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.eclipse.paho.mqttv5.client.MqttClient;
import org.eclipse.paho.mqttv5.common.MqttException;

import java.util.List;

/**
 * mqtt Client
 *
 * @author muht
 * @create 2025/4/18 16:45
 **/
@Slf4j
@Getter
@Setter
@EqualsAndHashCode
public class DeviceMqttClient extends MqttClient {



    private String deviceName;



    private String deviceCode;



    private Integer interval;



    private String ip;



    private String pubTopic;



    private List<JSONObject> samples;



    private SamplesRuleEnum samplesRule;

    public DeviceMqttClient(String serverURI, String deviceCode) throws MqttException {
        super(serverURI, deviceCode);
        this.deviceCode = deviceCode;
        WmsMqttCallback wmsMqttCallback = new WmsMqttCallback(serverURI, deviceCode);
        this.setCallback(wmsMqttCallback);
    }
}
