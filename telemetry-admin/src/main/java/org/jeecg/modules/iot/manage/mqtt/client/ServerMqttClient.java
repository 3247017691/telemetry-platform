package org.jeecg.modules.iot.manage.mqtt.client;

import org.jeecg.modules.iot.base.config.MqttConfig;
import org.jeecg.modules.iot.base.mqtt.constant.Const;
import org.jeecg.modules.iot.base.mqtt.constant.MqttClientType;
import org.jeecg.modules.iot.base.mqtt.constant.MqttTopicEnum;
import lombok.extern.slf4j.Slf4j;
import org.eclipse.paho.mqttv5.client.MqttClient;
import org.eclipse.paho.mqttv5.client.MqttConnectionOptions;
import org.eclipse.paho.mqttv5.common.MqttException;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.stereotype.Component;

/**
 * ServersMQTTClient
 * mqtt broker web Addresshttp://118.178.184.211:18083/
 * user=admin
 * password=admin_admin
 * @author muht
 * @create 2025/4/21 15:01
 **/
@Slf4j
@Component
public class ServerMqttClient extends MqttClient implements InitializingBean {

    private MqttConfig mqttConfig;




    private final ServerMqttCallback serverMqttCallback;

    public ServerMqttClient(MqttConfig mqttConfig, ServerMqttCallback serverMqttCallback) throws MqttException {
        super(mqttConfig.getBrokerUri(), mqttConfig.getServerClientId());
        this.serverMqttCallback = serverMqttCallback;
        this.mqttConfig = mqttConfig;
    }






    @Override
    public void afterPropertiesSet() throws Exception {
        try {
 
            this.setCallback(serverMqttCallback);

            MqttConnectionOptions options = new MqttConnectionOptions();
            options.setAutomaticReconnect(true);
            if(mqttConfig.getPassword() != null){
                options.setPassword(mqttConfig.getPassword().getBytes());
            }


 
            this.connect(options);

 
            for (MqttTopicEnum topic : MqttTopicEnum.getBySubscriber(MqttClientType.SERVER)) {
                this.subscribe(topic.getTopic(), Const.DEF_QOS);
            }

            log.info("Service-endlistening isactive anddata isbeingreported on thelisteningdevice...");
        } catch (Exception e) {
            log.error("Service-PurposeConnection broker Unusual", e);
        }
    }
}
