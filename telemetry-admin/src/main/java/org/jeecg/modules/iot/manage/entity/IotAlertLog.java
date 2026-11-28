package org.jeecg.modules.iot.manage.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;
import org.jeecgframework.poi.excel.annotation.Excel;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

/**
 * @Description: Alarmlogform
 * @Author: jeecg-boot
 * @Date:   2025-05-06
 * @Version: V1.0
 */
@Data
@TableName("wms_iot_alert_log")
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
@Schema(description="Alarmlogform")
public class IotAlertLog implements Serializable {
    private static final long serialVersionUID = 1L;

 
	@TableId(type = IdType.ASSIGN_ID)
    @Schema(description = "PrimaryKey")
    private String id;
 
    @Schema(description = "Creator")
    private String createBy;
 
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @Schema(description = "CreateDate")
    private Date createTime;
 
    @Schema(description = "Updateer")
    private String updateBy;
 
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @Schema(description = "UpdateDate")
    private Date updateTime;
 
    @Schema(description = "Department")
    private String sysOrgCode;
 
	@Excel(name = "Thepolicerules.ID", width = 15)
    @Schema(description = "Thepolicerules.ID")
    private String ruleId;
 
	@Excel(name = "Name of thealarmrule", width = 15)
    @Schema(description = "Name of thealarmrule")
    private String ruleName;
 
	@Excel(name = "Thepolicerules.", width = 15)
    @Schema(description = "Thepolicerules.")
    private String ruleInfo;
 
	@Excel(name = "Policelevel", width = 15)
    @Schema(description = "Policelevel")
    private String alertLevel;
 
	@Excel(name = "Alarmdevicecode", width = 15)
    @Schema(description = "Alarmdevicecode")
    private String deviceCode;
 
	@Excel(name = "Name ofalarmdevice", width = 15)
    @Schema(description = "Name ofalarmdevice")
    private String deviceName;
 
    @Schema(description = "Indicatorscode")
    private String modelCode;
 
	@Excel(name = "UnusualData", width = 15)
    @Schema(description = "UnusualData")
    private Double alertData;
 
	@Excel(name = "Processingprogress", width = 15)
    @Schema(description = "Processingprogress")
    private String processStatus;
 
	@Excel(name = "Processing time", width = 15)
    @Schema(description = "Processing time")
    private String processTime;
 
	@Excel(name = "Processing", width = 15)
    @Schema(description = "Processing")
    private String processPlan;
 
	@Excel(name = "Call thepolice.", width = 20, format = "yyyy-MM-dd HH:mm:ss")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @Schema(description = "Call thepolice.")
    private Date alertTime;
 
	@Excel(name = "NotificationInformation", width = 15)
    @Schema(description = "NotificationInformation")
    private String notifyInfo;
 
	@Excel(name = "Remarks", width = 15)
    @Schema(description = "Remarks")
    private String remark;
 
    private String productName;



    private String productCode;



    private String warehouseName;
    @TableField(exist = false)
    private String unit;
    @Schema(description = "TenantID")
    private Integer tenantId;
    @TableField(exist = false)
    private String warehouseCodes;
}
