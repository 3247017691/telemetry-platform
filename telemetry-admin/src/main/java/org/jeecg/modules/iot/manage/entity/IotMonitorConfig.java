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
 * @Description: MonitorProfile
 * @Author: jeecg-boot
 * @Date:   2025-05-01
 * @Version: V1.0
 */
@Data
@TableName("wms_iot_monitor_config")
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
@Schema(description="MonitorProfile")
public class IotMonitorConfig implements Serializable {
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
 
	@Excel(name = "Productscode", width = 15)
    @Schema(description = "Productscode")
    private String productCode;
 
	@Excel(name = "Productname", width = 15)
    @Schema(description = "Productname")
    private String productName;
 
	@Excel(name = "DeviceEncoding", width = 15)
    @Schema(description = "DeviceEncoding")
    private String deviceCode;
 
	@Excel(name = "DeviceName", width = 15)
    @Schema(description = "DeviceName")
    private String deviceName;
 
	@Excel(name = "Textmodelencoding", width = 15)
    @Schema(description = "Textmodelencoding")
    private String modelCode;
 
	@Excel(name = "Name of theobjectmodel", width = 15)
    @Schema(description = "Name of theobjectmodel")
    private String modelName;
    @Excel(name = "Units", width = 15)
    @Schema(description = "Units")
    private String unit;
    @Schema(description = "TenantID")
    private Integer tenantId;
    @TableField(exist = false)
    private String warehouseCodes;
    @Schema(description = "Equipment+WarehouseName")
    private String deviceWithWarehouseName;
}
