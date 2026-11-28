package org.jeecg.modules.iot.alert.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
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
 * @Description: Alarmlogform
 * @Author: jeecg-boot
 * @Date: 2025-05-06
 * @Version: V1.0
 */
@Data
@TableName("wms_iot_alert_log")
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
public class IotAlertLog implements Serializable {
    private static final long serialVersionUID = 1L;



    @TableId(type = IdType.ASSIGN_ID)
    private String id;



    private String createBy;



    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;



    private String updateBy;



    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date updateTime;



    private String sysOrgCode;



    private String ruleId;



    private String ruleName;



    private String ruleInfo;



    private String alertLevel;



    private String deviceCode;



    private String deviceName;



    private Double alertData;



    private String processStatus;



    private String processTime;



    private String processPlan;



    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date alertTime;



    private String notifyInfo;



    private String remark;



    private String modelCode;



    @TableField(exist = false)
    private String operator;



    @TableField(exist = false)
    private Double threshold;



    @TableField(exist = false)
    private Integer cycle;



    private String productName;



    private String productCode;



    private String warehouseName;



    private Integer tenantId;
}
