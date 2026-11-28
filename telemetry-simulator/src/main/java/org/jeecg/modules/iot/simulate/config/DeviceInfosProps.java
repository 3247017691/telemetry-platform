package org.jeecg.modules.iot.simulate.config;

import com.alibaba.fastjson2.JSONObject;
import org.jeecg.modules.iot.simulate.base.SamplesRuleEnum;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * @author muht
 * @date 2025/4/19 16:09
 */
@Data
@Component
@ConfigurationProperties(prefix = "device-infos")
public class DeviceInfosProps {



    private String brokerUri;



    private List<Device> devices;



    private Integer reportInterval;



    private String subTopic;



    private String pubTopic;

    @Data
    public static class Device {



        private String deviceName;



        private String deviceCode;



        private boolean enable = true;



        private String password = "wms-iot";



        private Integer reportInterval;



        private String subTopic;



        private String pubTopic;



        private List<JSONObject> samples;




        private String samplesRule = SamplesRuleEnum.LOOP.getName();
    }
}
