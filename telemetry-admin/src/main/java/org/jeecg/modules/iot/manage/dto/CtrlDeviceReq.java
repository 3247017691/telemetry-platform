package org.jeecg.modules.iot.manage.dto;

import lombok.Data;

/**
 * Equipmentcontrolrequest
 *
 * @author muht
 * @create 2025/5/8 10:26
 */
@Data
public class CtrlDeviceReq {



    private String deviceId;



    private String modelCode;



    private String args;
}
