package org.jeecg.modules.iot.manage.constant;


import lombok.AllArgsConstructor;
import lombok.Getter;




@Getter
@AllArgsConstructor
public enum DeviceStatusEnum {
    UNACTIVATE(-1, "Notactivated"),
    OFFLINE(0, "Offline"),
    ONLINE(1, "Online"),
    DISABLE(2, "Disable");




    private final Integer status;



    private final String statusName;







    public static DeviceStatusEnum getByStatus(Integer status) {
        for (DeviceStatusEnum e : values()) {
            if (e.status.equals(status)) {
                return e;
            }
        }
        return null;
    }

}
