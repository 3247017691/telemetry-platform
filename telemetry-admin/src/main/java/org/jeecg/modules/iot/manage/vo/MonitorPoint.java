package org.jeecg.modules.iot.manage.vo;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author muht
 * @date 2025/5/1 23:00
 */
@Data
@Accessors(chain = true)
public class MonitorPoint {



    private String modelCode;



    private String time;



    private Object value;
}
