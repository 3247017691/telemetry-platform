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
 * @Description: DeviceTable
 * @Author: jeecg-boot
 * @Date:   2025-04-24
 * @Version: V1.0
 */
@Data
@TableName("wms_iot_device")
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
@Schema(description="DeviceTable")
public class IotDevice implements Serializable {
    protected static final long serialVersionUID = 1L;
 
	@TableId(type = IdType.ASSIGN_ID)
    @Schema(description = "PrimaryKey")
    protected String id;
 
	@Excel(name = "DeviceName", width = 15)
    @Schema(description = "DeviceName")
    protected String deviceName;
 
	@Excel(name = "DeviceEncoding", width = 15)
    @Schema(description = "DeviceEncoding")
    protected String deviceCode;
 
	@Excel(name = "ProductNumber", width = 15)
    @Schema(description = "ProductNumber")
    protected String productCode;
 
    @Excel(name = "Products ofwhich they are", width = 15)
    @Schema(description = "Products ofwhich they are")
    protected String productName;
 
    @Excel(name = "DeviceStatus", width = 15)
    @Schema(description = "DeviceStatus, -1: Notactivated(InitialDefault), 0: Offline.1: Online,2: Disable")
    protected Integer deviceStatus;
 
	@Excel(name = "Enable/Disable", width = 15)
    @Schema(description = "Enable/Disable")
    protected String isEnable;
 
	@Excel(name = "DeviceRemarks", width = 15)
    @Schema(description = "DeviceRemarks")
    protected String remark;
 
    @Schema(description = "Creator")
    protected String createBy;
 
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @Schema(description = "CreateDate")
    protected Date createTime;
 
    @Schema(description = "Updateer")
    protected String updateBy;
 
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @Schema(description = "UpdateDate")
    protected Date updateTime;
 
    @Schema(description = "IPAddress")
    protected String ipAddr;
 
    @Schema(description = "WarehouseEncoding")
    protected String warehouseCode;
 
    @Schema(description = "Repository")
    protected String warehouseName;
    @TableField(exist = false)
    protected String deviceWithWarehouseName;
 
    @Schema(description = "PhotoAddress")
    @TableField(exist = false)
    protected String imageUrl;
    @Schema(description = "Department")
    private String sysOrgCode;



    @TableField(exist = false)
    private String warehouseCodes;
    @Schema(description = "TenantID")
    protected Integer tenantId;
}
