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
import org.jeecg.common.aspect.annotation.Dict;
import org.jeecgframework.poi.excel.annotation.Excel;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

/**
 * @Description: List ofequipmentproducts
 * @Author: jeecg-boot
 * @Date:   2025-04-24
 * @Version: V1.0
 */
@Data
@TableName("wms_iot_product")
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
@Schema(description="List ofequipmentproducts")
public class IotProduct implements Serializable {
    private static final long serialVersionUID = 1L;

 
	@TableId(type = IdType.ASSIGN_ID)
    @Schema(description = "PrimaryKey")
    private String id;
 
	@Excel(name = "Productname", width = 15)
    @Schema(description = "Productname")
    private String productName;
 
	@Excel(name = "ProductEncoding", width = 15)
    @Schema(description = "ProductEncoding")
    private String productCode;
 
	@Excel(name = "NodeType", width = 15, dicCode = "product_node_type_dict")
	@Dict(dicCode = "product_node_type_dict")
    @Schema(description = "NodeType")
    private String nodeType;
 
	@Excel(name = "Networking", width = 15, dicCode = "product_network_mode_dict")
	@Dict(dicCode = "product_network_mode_dict")
    @Schema(description = "Networking")
    private String networkMode;
 
	@Excel(name = "Method ofauthentication", width = 15)
    @Schema(description = "Method ofauthentication")
    private String authType;
 
	@Excel(name = "ProductDescription", width = 15)
    @Schema(description = "ProductDescription")
    private String productDesc;
 
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @Schema(description = "CreateDate")
    private Date createTime;
 
    @Schema(description = "Creator")
    private String createBy;
 
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @Schema(description = "UpdateDate")
    private Date updateTime;



    @Schema(description = "PictureURL")
    private String imageUrl;



    @TableField(exist = false)
    @Schema(description = "Number ofassociateddevices")
    private Integer num;
    @Schema(description = "Department")
    private String sysOrgCode;
    @Schema(description = "TenantID")
    private Integer tenantId;
}
