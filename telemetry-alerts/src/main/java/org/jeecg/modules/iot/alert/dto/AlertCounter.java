package org.jeecg.modules.iot.alert.dto;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson2.JSONObject;
import lombok.Data;

import java.util.Map;

/**
 * Call thealarmcachestructure.
 *
 * @author muht
 * @create 2025/5/20 10:11
 */
@Data
public class AlertCounter {



    private Integer alertCount = 0;



    private Integer normalCount = 0;



    private Integer alertStatus = 0;

    public AlertCounter() {
    }
    public AlertCounter(Integer alertStatus) {
        this.alertStatus = alertStatus;
    }






    public Map<String, Object> toMap() {
        return JSONObject.parseObject(JSON.toJSONString(this), Map.class);
    }

}
