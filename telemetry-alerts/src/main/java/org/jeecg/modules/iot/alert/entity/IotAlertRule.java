package org.jeecg.modules.iot.alert.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

/**
 * @Description: Thealarmprotocol.
 * @Author: jeecg-boot
 * @Date:   2025-05-03
 * @Version: V1.0
 */
@Data
@TableName("wms_iot_alert_rule")
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
public class IotAlertRule implements Serializable {
    private static final long serialVersionUID = 1L;

 
	@TableId(type = IdType.ASSIGN_ID)
    private String id;
 
    private String createBy;
 
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    private Date createTime;
 
    private String updateBy;
 
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    private Date updateTime;
 
    private String sysOrgCode;
 
    private String alertName;
 
    private String productCode;
 
    private String productName;
 
    private String deviceCode;
 
    private String deviceName;
 
    private String modelCode;
 
    private String modelName;
 
    private String alertLevel;
 
    private String operator;
 
    private Double threshold;
 
    private Integer cycle;
 
    private Integer ignoreDuration;
 
    private String isEnable;
 
    private String notifyType;



    private Integer tenantId;
}
