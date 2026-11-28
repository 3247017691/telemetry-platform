package org.jeecg.modules.iot.alert.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.jeecg.modules.iot.alert.entity.IotAlertRule;

import java.util.List;

/**
 * @Description: Thealarmprotocol.
 * @Author: jeecg-boot
 * @Date: 2025-05-03
 * @Version: V1.0
 */
public interface IIotAlertRuleService extends IService<IotAlertRule> {








    List<IotAlertRule> queryAlertRules(String deviceCode);
}
