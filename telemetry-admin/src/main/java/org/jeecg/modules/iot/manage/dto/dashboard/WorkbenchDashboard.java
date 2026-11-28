package org.jeecg.modules.iot.manage.dto.dashboard;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * Workstationdashboard
 *
 * @author muht
 * @create 2025/5/13 14:12
 */
@Data
public class WorkbenchDashboard {
    @Schema(description = "Countinginformation")
    private CounterInfo counterInfo;
    @Schema(description = "Distribution ofproducts")
    private List<ProductRatio> productRatios;
    @Schema(description = "DeviceStatusList")
    private List<DeviceStatusChart> deviceStatusList;
    @Schema(description = "Call thepolice.")
    private List<AlertRank> alertRanks;
    @Schema(description = "Distribution ofequipment")
    private DeviceDistribution deviceDistribution;
    @Schema(description = "Devicealarm.")
    private DeviceAlertInfo deviceAlertInfo;
}
