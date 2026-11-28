package org.jeecg.modules.iot.manage.constant;

import lombok.AllArgsConstructor;
import lombok.Getter;




@Getter
@AllArgsConstructor
public enum ModelTypeEnum {



    FIELD("field"),



    SERVICE("service");

    private String type;
}
