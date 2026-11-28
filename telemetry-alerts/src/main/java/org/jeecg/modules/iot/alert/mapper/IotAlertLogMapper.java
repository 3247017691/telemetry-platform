package org.jeecg.modules.iot.alert.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.jeecg.modules.iot.alert.entity.IotAlertLog;

import java.util.List;

/**
 * @Description: Alarmlogform
 * @Author: jeecg-boot
 * @Date: 2025-05-06
 * @Version: V1.0
 */
public interface IotAlertLogMapper extends BaseMapper<IotAlertLog> {






    List<IotAlertLog> selectUnsolvedAlertLogsAlongWithRule();








    void autoRecoverAlertLog(String ruleId, String processTime, String processPlan);
}
