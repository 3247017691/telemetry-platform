package org.jeecg.modules.iot.alert.service.impl;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.jeecg.modules.iot.alert.entity.IotAlertRule;
import org.jeecg.modules.iot.alert.mapper.IotAlertRuleMapper;
import org.jeecg.modules.iot.alert.service.IIotAlertRuleService;
import org.jeecg.modules.iot.base.mqtt.constant.RedisConst;
import lombok.extern.slf4j.Slf4j;
import org.jeecg.common.util.RedisUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @Description: Thealarmprotocol.
 * @Author: jeecg-boot
 * @Date: 2025-05-03
 * @Version: V1.0
 */
@Slf4j
@Service
public class IotAlertRuleServiceImpl extends ServiceImpl<IotAlertRuleMapper, IotAlertRule> implements IIotAlertRuleService {

    @Autowired
    private RedisUtil redisUtil;

    @Autowired
    private RedisTemplate redisTemplate;

    @Autowired
    private IotAlertRuleMapper iotAlertRuleMapper;

    @Override
    public List<IotAlertRule> queryAlertRules(String deviceCode) {
        // RedisConst.ALERT_RULE_KEY
        String alert_rule_key = String.format(RedisConst.ALERT_RULE_KEY, deviceCode);
 
        boolean exists = redisUtil.hasKey(alert_rule_key);
        List<IotAlertRule> alertRules;
        if (!exists) {
            synchronized (this) {
                exists = redisUtil.hasKey(alert_rule_key);
                if (!exists) {
 
                    alertRules = iotAlertRuleMapper.selectList(new LambdaQueryWrapper<IotAlertRule>()
                            .eq(IotAlertRule::getDeviceCode, deviceCode));
                    log.info("Query to dbAlertRules={}", alertRules);
 
                    this.batchSetAlertRulesToCache(deviceCode,alertRules);
                } else {
 
                    alertRules = batchGetAlertRulesFromCache(deviceCode);
                }
            }
        } else {
            alertRules = batchGetAlertRulesFromCache(deviceCode);
        }

        log.info("Query todeviceCode={} Thelist ofalarmrules is={}", deviceCode, alertRules);
        return alertRules;
    }
//    @Override
//    public List<IotAlertRule> queryAlertRules(String deviceCode) {
//        // RedisConst.ALERT_RULE_KEY
//        String keyPattern = String.format(RedisConst.ALERT_RULE_KEY, deviceCode, RedisConst.STAR);
//
//        List<IotAlertRule> alertRules;
//        List<String> ruleKeys = redisUtil.scan(keyPattern);
//        if (CollectionUtils.isEmpty(ruleKeys)) {
//            synchronized (this) {
//                List<String> ruleKeysAgain = redisUtil.scan(keyPattern);
//                if (CollectionUtils.isEmpty(ruleKeysAgain)) {
 
//                    alertRules = iotAlertRuleMapper.selectList(new LambdaQueryWrapper<IotAlertRule>()
//                            .eq(IotAlertRule::getDeviceCode, deviceCode));
 
 
//                    this.batchSetAlertRulesToCache(alertRules);
//                } else {
 
//                    alertRules = batchGetAlertRulesFromCache(ruleKeysAgain);
//                }
//            }
//        } else {
//            alertRules = batchGetAlertRulesFromCache(ruleKeys);
//        }
//
 
//        return alertRules;
//    }







    private List<IotAlertRule> batchGetAlertRulesFromCache(String deviceCode) {
        try {
            String alert_rule_key = String.format(RedisConst.ALERT_RULE_KEY, deviceCode);
 
            List<IotAlertRule> rules = new java.util.ArrayList<>();
 
            Map<String, Object> entries = redisTemplate.opsForHash().entries(alert_rule_key);
            entries.entrySet().forEach(entry -> {
                String ruleId = (String) entry.getKey();
                IotAlertRule rule = JSONObject.parseObject((String) entry.getValue(), IotAlertRule.class);
                rules.add( rule);
            });
            return rules;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
//    private List<IotAlertRule> batchGetAlertRulesFromCache(List<String> keys) {
 
//        List<Map<String, Object>> ruleMaps = redisTemplate.executePipelined(
//                (RedisCallback<Map<String, Object>>) connection -> {
//                    keys.forEach(key -> connection.hashCommands().hGetAll(key.getBytes()));
//                    return null;
//                });
//
//        List<IotAlertRule> rules = ruleMaps.stream()
//                .map(m -> JSONObject.parseObject(JSON.toJSONString(m), IotAlertRule.class))
//                .collect(Collectors.toList());
//        return rules;
//    }





    private void batchSetAlertRulesToCache(String deviceCode,List<IotAlertRule> alertRules) {
 
 
        Map<String, String> ruleMap = new HashMap<>();
 
        alertRules.stream().forEach(rule -> {
            ruleMap.put(rule.getId(), JSON.toJSONString(rule));
        });
 
        String key = String.format(RedisConst.ALERT_RULE_KEY, deviceCode);
        redisTemplate.opsForHash().putAll(key, ruleMap);
    }
//    private void batchSetAlertRulesToCache(List<IotAlertRule> alertRules) {
//        HashOperations hashOps = redisTemplate.opsForHash();
//
//        redisTemplate.executePipelined((RedisCallback<Object>) connection -> {
//            alertRules.forEach(rule -> {
//                String id = rule.getId();
//                String deviceCode = rule.getDeviceCode();
//                String redisKey = String.format(RedisConst.ALERT_RULE_KEY, deviceCode, id);
//                hashOps.putAll(redisKey, JSONObject.parseObject(JSON.toJSONString(rule), Map.class));
//                redisTemplate.expire(redisKey, 60, TimeUnit.SECONDS);
//            });
//            return null;
//        });
//    }
}
