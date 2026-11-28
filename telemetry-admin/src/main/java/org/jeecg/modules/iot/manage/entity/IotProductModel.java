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
 * @Description: Productmodel
 * @Author: jeecg-boot
 * @Date:   2025-04-24
 * @Version: V1.0
 */
@Data
@TableName("wms_iot_product_model")
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
@Schema(description="Productmodel")
public class IotProductModel implements Serializable {
    private static final long serialVersionUID = 1L;

 
	@TableId(type = IdType.ASSIGN_ID)
    @Schema(description = "PrimaryKey")
    private String id;
 
	@Excel(name = "FunctionName", width = 15)
    @Schema(description = "FunctionName")
    private String modelName;
 
	@Excel(name = "FunctionEncoding", width = 15)
    @Schema(description = "FunctionEncoding")
    private String code;
 
	@Excel(name = "FunctionType", width = 15, dicCode = "model_type_dict")
	@Dict(dicCode = "model_type_dict")
    @Schema(description = "FunctionType")
    private String type;
 
	@Excel(name = "ProductEncoding", width = 15)
    @Schema(description = "ProductEncoding")
    private String productCode;
 
	@Excel(name = "Command", width = 15)
    @Schema(description = "Command")
    private String command;
 
	@Excel(name = "Whetheror not toparticipate", width = 15, dicCode = "yes_no_dict")
	@Dict(dicCode = "yes_no_dict")
    @Schema(description = "Whetheror not toparticipate")
    private Integer needExtraArg;
 
	@Excel(name = "ParameterType", width = 15, dicCode = "model_arg_type_dict")
	@Dict(dicCode = "model_arg_type_dict")
    @Schema(description = "ParameterType")
    private String argType;
 
	@Excel(name = "FunctionDescription", width = 15)
    @Schema(description = "FunctionDescription")
    private String modelDesc;
 
    @Schema(description = "Creator")
    private String createBy;
 
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @Schema(description = "CreateDate")
    private Date createTime;
 
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @Schema(description = "UpdateDate")
    private Date updateTime;
 
    @Schema(description = "Units")
    private String unit;
    @Schema(description = "Department")
    private String sysOrgCode;
    @Schema(description = "TenantID")
    private Integer tenantId;
}
