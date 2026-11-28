package org.jeecg.modules.iot.manage.dto.dashboard;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Equipmentstatustables
 *
 * @author muht
 * @create 2025/5/13 15:05
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DeviceStatusChart {
    @Schema(description = "Productname")
    private String productName;
    @Schema(description = "Notactivated")
    private Integer unactivatedCount = 0;
    @Schema(description = "Offline")
    private Integer offlineCount = 0;
    @Schema(description = "Online")
    private Integer onlineCount = 0;
    @Schema(description = "Disable")
    private Integer disabledCount = 0;

    public DeviceStatusChart(String productName) {
        this.productName = productName;
    }
}
