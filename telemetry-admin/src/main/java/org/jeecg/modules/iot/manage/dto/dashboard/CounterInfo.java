package org.jeecg.modules.iot.manage.dto.dashboard;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * Counter
 *
 * @author muht
 * @create 2025/5/13 14:24
 */
@Data
public class CounterInfo {
    @Schema(description = "Number ofproducts")
    private Integer productCount;
    @Schema(description = "Number ofequipment")
    private Integer deviceCount;
    @Schema(description = "Currentalarmdevice")
    private Integer alertDeviceCount;
    @Schema(description = "Currentalarmmessage")
    private Integer currentAlertCount;
    @Schema(description = "Near7God-awfulalarm.")
    private Integer last7DaysAlertCount;
}
