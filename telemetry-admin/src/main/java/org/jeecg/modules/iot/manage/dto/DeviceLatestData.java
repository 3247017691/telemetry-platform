package org.jeecg.modules.iot.manage.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * @author muht
 * @create 2025/5/5 16:22
 */
@Data
@AllArgsConstructor
public class DeviceLatestData {



    private String field;



    private Object value;



    private Long time;
}
