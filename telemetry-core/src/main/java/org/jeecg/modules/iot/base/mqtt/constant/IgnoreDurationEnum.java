package org.jeecg.modules.iot.base.mqtt.constant;


import lombok.AllArgsConstructor;
import lombok.Getter;




@Getter
@AllArgsConstructor
public enum IgnoreDurationEnum {
    ONE_MINUTE(1, 60),
    TEN_MINUTES(2, 10 * 60),
    HALF_HOUR(3, 30 * 60),
    ONE_HOUR(4, 60 * 60),
    ONE_DAY(5, 24 * 60 * 60);




    private Integer idx;



    private Integer seconds;

    public static IgnoreDurationEnum getByIdx(Integer idx) {
        for (IgnoreDurationEnum e : values()) {
            if (e.getIdx().equals(idx)) {
                return e;
            }
        }
 
        return TEN_MINUTES;
    }







    public static Integer getSecByIdx(Integer idx) {
        return getByIdx(idx).getSeconds();
    }







    public static Integer getIdxBySec(Integer sec) {
        for (IgnoreDurationEnum e : values()) {
            if (e.getSeconds().equals(sec)) {
                return e.getIdx();
            }
        }
        return null;
    }
}
