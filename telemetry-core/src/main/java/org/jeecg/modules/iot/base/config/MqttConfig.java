package org.jeecg.modules.iot.base.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * Mqtt ConfigureProperties
 *
 * @author muht
 * @create 2025/4/18 17:31
 **/
@Data
@Component
@ConfigurationProperties(prefix = "mqtt")
public class MqttConfig {



    private String brokerUri;



    private String serverClientId;



    private String password;



    private Integer reportInterval = 6;
}
