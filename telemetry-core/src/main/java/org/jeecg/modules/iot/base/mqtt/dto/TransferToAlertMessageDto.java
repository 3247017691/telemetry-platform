package org.jeecg.modules.iot.base.mqtt.dto;

import lombok.Data;

/**
 * manage -> alert Transmissiondatastructure
 * @author muht
 * @create 2025/5/5 18:19
 */
@Data
public class TransferToAlertMessageDto {



    private String deviceCode;



    private String deviceName;



    private Object data;
}
