package org.jeecg.modules.iot.manage.service;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson2.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.jeecg.modules.iot.base.mqtt.constant.CRUD;
import org.jeecg.modules.iot.base.mqtt.constant.RedisConst;
import lombok.extern.slf4j.Slf4j;
import org.jeecg.common.util.RedisUtil;
import org.jeecg.modules.iot.manage.constant.DeviceStatusEnum;
import org.jeecg.modules.iot.manage.entity.IotAlertRule;
import org.jeecg.modules.iot.manage.entity.IotDevice;
import org.jeecg.modules.iot.manage.entity.IotProductModel;
import org.jeecg.modules.iot.manage.mapper.IotDeviceMapper;
import org.jeecg.modules.iot.manage.mapper.IotProductModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * CacheUnifiedOperations
 *
 * @author muht
 * @create 2025/5/6 16:08
 */
@Slf4j
@Component
public class CacheService {

    @Autowired
    private RedisUtil redisUtil;

    @Autowired
    private IotDeviceMapper deviceMapper;

    @Autowired
    private IotProductModelMapper productModelMapper;







    public void processDeviceCache(CRUD crud, IotDevice device) {
        try {
            String deviceKey = String.format(RedisConst.DEVICE_ENTITY_CACHE_KEY, device.getDeviceCode());
            if (CRUD.CREATE.equals(crud) || CRUD.UPDATE.equals(crud)) {
                redisUtil.hmset(deviceKey, JSONObject.parseObject(JSON.toJSONString(device), Map.class));
            } else {
                redisUtil.del(deviceKey);
            }
        } catch (Exception e) {
            log.error("Syncdevicecacheanomaly!", e);
        }
    }




    public synchronized Map<String, Object> initDeviceStatusTable() {
        Map<Object, Object> onlineMap = redisUtil.hmget(RedisConst.DEVICE_STATUS_TABLE_KEY);
        if (CollectionUtils.isEmpty(onlineMap)) {
            List<IotDevice> devices = deviceMapper.selectList(
                    new LambdaQueryWrapper<IotDevice>().select(IotDevice.class, o -> o.getColumn().equals("device_code")));
            List<String> deviceCodes = devices.stream().map(IotDevice::getDeviceCode).toList();
            log.info("Thelist offulldevicecodes that you have tosearch for is{}", deviceCodes);
            Map<String, Object> onlineTableMap = deviceCodes.stream()
                    .collect(Collectors.toMap(code -> code, code -> DeviceStatusEnum.OFFLINE.getStatus()));
            redisUtil.hmset(RedisConst.DEVICE_STATUS_TABLE_KEY, onlineTableMap);
            return onlineTableMap;
        }

        return onlineMap.entrySet().stream()
                .collect(Collectors.toMap(e -> e.getKey().toString(), e -> e.getValue()));
    }








    public IotDevice getDevice(String deviceCode) {
        String deviceKey = String.format(RedisConst.DEVICE_ENTITY_CACHE_KEY, deviceCode);
        Map<Object, Object> d = redisUtil.hmget(deviceKey);
        IotDevice device;
        if (CollectionUtils.isEmpty(d)) {
            synchronized (this) {
                d = redisUtil.hmget(deviceKey);
                if (CollectionUtils.isEmpty(d)) {
 
                    device = deviceMapper.selectOne(new LambdaQueryWrapper<IotDevice>().eq(IotDevice::getDeviceCode, deviceCode));
                    if (device != null) {
 
                        this.processDeviceCache(CRUD.CREATE, device);
                    } else {
 
                        return null;
                    }
                } else {
 
                    device = JSONObject.parseObject(JSON.toJSONString(d), IotDevice.class);
                }
            }
        } else {
            device = JSONObject.parseObject(JSON.toJSONString(d), IotDevice.class);
        }
        return device;
    }




    public void processModelCache(CRUD crud, IotProductModel model) {
        try {
            String mappingCacheKey = String.format(RedisConst.PRODUCT_MODEL_MAPPING_CACHE_KEY, model.getProductCode());
            if (CRUD.CREATE.equals(crud) || CRUD.UPDATE.equals(crud)) {
                redisUtil.hset(mappingCacheKey, model.getCode(), model.getType(), RedisConst.EXPIRE_60s);
            } else if (CRUD.DELETE.equals(crud)) {
                redisUtil.hdel(mappingCacheKey, model.getCode());
            }
        } catch (Exception e) {
            log.error("Synchronizationmodelcacheabnormal!", e);
        }
    }







    public Map<String, String> getModelCodesByProductCode(String productCode) {
 
        String mappingCacheKey = String.format(RedisConst.PRODUCT_MODEL_MAPPING_CACHE_KEY, productCode);
        Map<Object, Object> modelsMap = redisUtil.hmget(mappingCacheKey);
        Map<String, String> modelCodeMap = new HashMap<>();
        if (CollectionUtils.isEmpty(modelsMap)) {
            synchronized (this) {
                modelsMap = redisUtil.hmget(mappingCacheKey);
                if (CollectionUtils.isEmpty(modelsMap)) {
 
                    List<IotProductModel> models = productModelMapper.selectList(new LambdaQueryWrapper<IotProductModel>()
                            .eq(IotProductModel::getProductCode, productCode));
 
                    if (CollectionUtils.isEmpty(models)) {
                        return modelCodeMap;
                    } else {
                        Map<String, Object> modelMap = models.stream().collect(Collectors.toMap(m -> m.getCode(), m -> m.getType()));
                        modelCodeMap = models.stream().collect(Collectors.toMap(m -> m.getCode(), m -> m.getType()));
                        redisUtil.hmset(mappingCacheKey,modelMap,
                                RedisConst.EXPIRE_60s);
                    }
                } else {
                    modelCodeMap = JSONObject.parseObject(JSON.toJSONString(modelsMap), Map.class);
                }
            }
        } else {
            modelCodeMap = JSONObject.parseObject(JSON.toJSONString(modelsMap), Map.class);
        }

        return modelCodeMap;
    }







    public void processAlertRuleCache(CRUD crud, IotAlertRule alertRule) {
        try {
            String ruleCacheKey = String.format(RedisConst.ALERT_RULE_KEY, alertRule.getDeviceCode());
            if (CRUD.CREATE.equals(crud) || CRUD.UPDATE.equals(crud)) {
 
                Map<String, Object> alertRuleMap = new HashMap<>();
                alertRuleMap.put(alertRule.getId(), JSON.toJSONString(alertRule));
                redisUtil.hmset(ruleCacheKey, alertRuleMap);
            } else if (CRUD.DELETE.equals(crud)) {
                redisUtil.del(ruleCacheKey);
            }
        } catch (Exception e) {
            log.error("Synchronization CacheUnusual!", e);
        }
    }
//    public void processAlertRuleCache(CRUD crud, IotAlertRule alertRule) {
//        try {
//            String ruleCacheKey = String.format(RedisConst.ALERT_RULE_KEY, alertRule.getDeviceCode(), alertRule.getId());
//            if (CRUD.CREATE.equals(crud) || CRUD.UPDATE.equals(crud)) {
//                redisUtil.hmset(ruleCacheKey, JSONObject.parseObject(JSON.toJSONString(alertRule), Map.class));
//            } else if (CRUD.DELETE.equals(crud)) {
//                redisUtil.del(ruleCacheKey);
//            }
//        } catch (Exception e) {
 
//        }
//    }
}
