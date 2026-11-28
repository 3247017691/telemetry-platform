package org.jeecg.modules.iot.manage.dto.dashboard;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * Distribution ofequipment
 *
 * @author muht
 * @create 2025/5/16 09:28
 */
@Data
public class DeviceDistribution {
    @Schema(description = "WarehouseNumber")
    private String warehouseName;
    @Schema(description = "Number ofproducts")
    private Integer productCount;
    @Schema(description = "Number ofequipment")
    private Integer deviceCount;
    @Schema(description = "Call thepolice.")
    private Integer alertCount;
    @Schema(description = "List ofProductDevices")
    private List<ProductDevices> productDevicesList;




    @Data
    public static class ProductDevices {
        @Schema(description = "Productname")
        private String productName;
        @Schema(description = "DeviceInformationList")
        private List<DeviceInfo> devices;
    }




    @Data
    public static class DeviceInfo {
        @Schema(description = "DeviceName")
        private String deviceName;
        @Schema(description = "DeviceStatus")
        private String statusName;
        @Schema(description = "AlarmStatus")
        private String alertStatus;
    }
}
