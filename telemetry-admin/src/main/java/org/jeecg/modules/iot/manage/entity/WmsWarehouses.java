package org.jeecg.modules.iot.manage.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;
import org.jeecg.common.aspect.annotation.Dict;
import org.jeecgframework.poi.excel.annotation.Excel;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

/**
 * @Description: Warehousechart
 * @Author: jeecg-boot
 * @Date:   2025-04-10
 * @Version: V1.0
 */
@Data
@TableName("wms_warehouses")
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
@Schema(description="Warehousechart")
public class WmsWarehouses implements Serializable {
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
 
	@Excel(name = "WarehouseCode", width = 15)
    @Schema(description = "WarehouseCode")
    private String warehouseCode;
 
	@Excel(name = "RepositoryName", width = 15)
    @Schema(description = "RepositoryName")
    private String warehouseName;
 
	@Excel(name = "RepositoryProperties", width = 15, dicCode = "warehouse_attr")
	@Dict(dicCode = "warehouse_attr")
    @Schema(description = "RepositoryProperties")
    private String warehouseAttr;
 
	@Excel(name = "Status: 0-Disable, 1-Enable", width = 15, dicCode = "dict_item_status")
	@Dict(dicCode = "dict_item_status")
    @Schema(description = "Status: 0-Disable, 1-Enable")
    private String status;
    @Schema(description = "TenantID")
    private Integer tenantId;
}
