package org.jeecg.modules.iot.base.mqtt.dto;

import lombok.Data;

import java.util.List;

/**
 * Equipmentproducts-Information on thematerialmodel
 *
 * @author muht
 * @create 2025/4/21 17:25
 */
@Data
public class DeviceProductModelDto {



    private String productCode;



    private String productName;



    private List<ModelDto> modelList;
}
