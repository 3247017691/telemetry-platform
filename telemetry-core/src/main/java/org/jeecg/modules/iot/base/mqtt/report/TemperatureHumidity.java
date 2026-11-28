package org.jeecg.modules.iot.base.mqtt.report;

import lombok.Data;

/**
 * TemperatureDataObject
 *
 * @author muht
 * @create 2025/4/21 14:02
 **/
@Data
public class TemperatureHumidity {



    private Double temperature;



    private Integer humidity;
}
