package org.jeecg.modules.iot.manage.vo;

import lombok.Data;

/**
 * DeviceFunctions
 *
 * @author muht
 * @create 2025/5/5 15:35
 */
@Data
public class DeviceServiceModel {



    private String modelCode;



    private String modelName;



    private String command;



    private Integer needExtraArg;



    private String argType;



    private String modelDesc;
}
