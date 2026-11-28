package org.jeecg.modules.iot.manage.dto.dashboard;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * Call thepolice.
 *
 * @author muht
 * @create 2025/5/15 09:41
 */
@Data
public class AlertRank {
    @Schema(description = "Rank")
    private Integer rankNo;
    @Schema(description = "DeviceEncoding")
    private String deviceCode;
    @Schema(description = "DeviceName")
    private String deviceName;
    @Schema(description = "Number ofcalls")
    private Long alertCount;
    @Schema(description = "Ring")
    private Long prevDiff;
}
