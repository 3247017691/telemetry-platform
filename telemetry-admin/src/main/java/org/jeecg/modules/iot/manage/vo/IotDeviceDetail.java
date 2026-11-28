package org.jeecg.modules.iot.manage.vo;

import lombok.Data;
import org.jeecg.modules.iot.manage.entity.IotDevice;

/**
 * DeviceDetails
 *
 * @author muht
 * @create 2025/5/5 11:46
 */
@Data
public class IotDeviceDetail extends IotDevice {



    private String networkMode;



    private String authType;



    private String nodeType;
}
