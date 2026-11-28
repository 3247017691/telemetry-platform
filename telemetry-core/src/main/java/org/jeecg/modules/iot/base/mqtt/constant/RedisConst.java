package org.jeecg.modules.iot.base.mqtt.constant;

/**
 * @author muht
 * @date 2025/5/4 09:57
 */
public class RedisConst {





    public static final String DEVICE_ENTITY_CACHE_KEY = "wms:iot:device:%s";





    public static final String DEVICE_HEARTBEAT_KEY = "wms:iot:device-heartbeat:%s";




    public static final String DEVICE_STATUS_TABLE_KEY = "wms:iot:device-status";





    public static final String ALERT_RULE_KEY = "wms:iot:alert-rule:%s";
//    public static final String ALERT_RULE_KEY = "wms:iot:alert-rule:%s:%s";





    public static final String PRODUCT_MODEL_MAPPING_CACHE_KEY = "wms:iot:product_models:%s";



    public static final String STAR = "*";





    public static final String ALERT_COUNTER_HASH_KEY = "wms:iot:alert-counter:%s:%s";




    public static final String ALERT_QUIET_CACHE_KEY = "wms:iot:alert-quiet:%s";



    public static final String DEVICE_STATUS = "deviceStatus";



    public static final String IP_ADDR = "ipAddr";



    public static final Integer EXPIRE_60s = 60;
}
