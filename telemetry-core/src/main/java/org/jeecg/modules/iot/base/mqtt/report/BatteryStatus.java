package org.jeecg.modules.iot.base.mqtt.report;

import lombok.Data;

/**
 * Electricity
 *
 * @author muht
 * @create 2025/4/21 15:56
 */
@Data
public class BatteryStatus {



    private Double electricityRatio;



    private Integer leftWorkTime;
}
