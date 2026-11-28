package org.jeecg.modules.iot.manage.dto.dashboard;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * Devicealertinformation(Unsolvedpolice call.)
 *
 * @author muht
 * @create 2025/5/16 10:56
 */
@Data
public class DeviceAlertInfo {
    @Schema(description = "Emergencynumber")
    private Integer emerCount;
    @Schema(description = "Emergencyrate")
    private Double emerRatio;
    @Schema(description = "Number ofwarnings")
    private Integer warnCount;
    @Schema(description = "Warning %1")
    private Double warnRatio;
    @Schema(description = "General")
    private Integer generalCount;
    @Schema(description = "Generalrate")
    private Double generalRatio;
    @Schema(description = "AlarmInfoList Rewind")
    private List<AlertLogInfo> alertLogs;




    @Data
    public static class AlertLogInfo {
        @Schema(description = "Call thepolicelog.id")
        private String id;
        @Schema(description = "Name of thealarmrule")
        private String ruleName;
        @Schema(description = "Associateddevicename")
        private String deviceName;
        @Schema(description = "Call thepolice.")
        private String alertTime;
        @Schema(description = "Policelevel")
        private String alertLevel;
    }
}
