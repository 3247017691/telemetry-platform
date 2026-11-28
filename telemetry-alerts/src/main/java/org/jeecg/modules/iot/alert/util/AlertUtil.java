package org.jeecg.modules.iot.alert.util;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import org.jeecg.modules.iot.alert.entity.IotAlertRule;
import org.jeecg.modules.iot.base.mqtt.constant.CompareOperatorEnum;
import org.jeecg.modules.iot.base.mqtt.dto.TransferToAlertMessageDto;
import org.jeecg.modules.iot.base.mqtt.exception.BusiException;

/**
 * CommonLogicalToolClass
 *
 * @author muht
 * @create 2025/5/6 14:29
 */
public class AlertUtil {








    public static Double getFieldData(TransferToAlertMessageDto messageDto, String field) {
        JSONObject reportDatas = JSON.parseObject(JSON.toJSONString(messageDto.getData()));
        return reportDatas.getDouble(field);
    }







    public static JSONObject getJsonData(TransferToAlertMessageDto messageDto) {
        return JSON.parseObject(JSON.toJSONString(messageDto.getData()));
    }








    public static boolean isOverRuleThreshold(Double fieldData, IotAlertRule rule) {
        if (rule == null || rule.getThreshold() == null || rule.getOperator() == null) {
            throw new BusiException("isOverRuleThreshold Its notnormal.ruleKeydataempty");
        }
        CompareOperatorEnum operatorEnum = CompareOperatorEnum.getOperatorEnum(rule.getOperator());
        Double threshold = rule.getThreshold();
        return operatorEnum.getCompareFunc().compare(fieldData, threshold);
    }

}
