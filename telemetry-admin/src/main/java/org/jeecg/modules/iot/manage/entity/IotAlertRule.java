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
 * @Description: Thealarmprotocol.
 * @Author: jeecg-boot
 * @Date:   2025-05-03
 * @Version: V1.0
 */
@Data
@TableName("wms_iot_alert_rule")
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
@Schema(description="Thealarmprotocol.")
public class IotAlertRule implements Serializable {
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
 
	@Excel(name = "Name of thepolicerules", width = 15)
    @Schema(description = "Name of thepolicerules")
    private String alertName;
 
	@Excel(name = "ProductEncoding", width = 15)
    @Schema(description = "ProductEncoding")
    private String productCode;
 
	@Excel(name = "Products ofwhich they are", width = 15)
    @Schema(description = "Products ofwhich they are")
    private String productName;
 
	@Excel(name = "DeviceEncoding", width = 15)
    @Schema(description = "DeviceEncoding")
    private String deviceCode;
 
	@Excel(name = "Associatedequipment", width = 15)
    @Schema(description = "Associatedequipment")
    private String deviceName;
 
	@Excel(name = "IndicatorEncoding", width = 15)
    @Schema(description = "IndicatorEncoding")
    private String modelCode;
 
	@Excel(name = "Monitoringindicators", width = 15)
    @Schema(description = "Monitoringindicators")
    private String modelName;
 
	@Excel(name = "Policelevel", width = 15)
    @Schema(description = "Policelevel")
    private String alertLevel;
 
	@Excel(name = "Operators", width = 15)
    @Schema(description = "Operators")
    private String operator;
 
	@Excel(name = "Threshold", width = 15)
    @Schema(description = "Threshold")
    private Double threshold;
 
	@Excel(name = "Continuouscycle", width = 15)
    @Schema(description = "Continuouscycle")
    private Integer cycle;
 
	@Excel(name = "Silencecycle", width = 15)
    @Schema(description = "Silencecycle")
    private Integer ignoreDuration;
 
	@Excel(name = "Enable/Disable", width = 15)
    @Schema(description = "Enable/Disable")
    private String isEnable;
 
	@Excel(name = "Method ofnotification", width = 15)
    @Schema(description = "Method ofnotification")
    private String notifyType;
    @Schema(description = "TenantID")
    private Integer tenantId;
    @TableField(exist = false)
    private String warehouseCodes;
    @Schema(description = "Repository")
    private String warehouseName;
}
