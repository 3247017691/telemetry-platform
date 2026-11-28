package org.jeecg.modules.iot.base.mqtt.constant;

import lombok.AllArgsConstructor;
import lombok.Getter;




@Getter
@AllArgsConstructor
public enum AlertLevelEnum {
    CRIT("crit", "Emergency", 1),
    WARN("warn", "Warning", 2),
    GENERAL("general", "General", 3);




    private String level;



    private String name;



    private Integer priority;







    public static AlertLevelEnum getAlertLevelEnum(String level) {
        if (level == null) {
            return null;
        }
        return AlertLevelEnum.valueOf(level.toUpperCase());
    }
}
