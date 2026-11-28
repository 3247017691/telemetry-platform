package org.jeecg.modules.iot.manage.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.jeecg.common.config.TenantContext;
import org.jeecg.common.constant.TenantConstant;
import org.jeecg.modules.iot.manage.entity.IotProductModel;
import org.jeecg.modules.iot.manage.service.IIotProductModelService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.jeecg.common.api.vo.Result;
import org.jeecg.common.aspect.annotation.AutoLog;
import org.jeecg.common.system.base.controller.JeecgController;
import org.jeecg.common.system.query.QueryGenerator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.Arrays;

 /**
 * @Description: Productmodel
 * @Author: jeecg-boot
 * @Date:   2025-04-24
 * @Version: V1.0
 */
@Tag(name="Models ofthings")
@RestController
@RequestMapping("/iot/manage/model")
@Slf4j
public class IotProductModelController extends JeecgController<IotProductModel, IIotProductModelService> {
	@Autowired
	private IIotProductModelService iotProductModelService;










 
	@Operation(summary="Productmodel-PageBreakList Query")
	@GetMapping(value = "/list")
	public Result<IPage<IotProductModel>> queryPageList(IotProductModel wmsIotProductModel,
														@RequestParam(name="pageNo", defaultValue="1") Integer pageNo,
														@RequestParam(name="pageSize", defaultValue="10") Integer pageSize,
														HttpServletRequest req) {
        QueryWrapper<IotProductModel> queryWrapper = QueryGenerator.initQueryWrapper(wmsIotProductModel, req.getParameterMap());
		Page<IotProductModel> page = new Page<>(pageNo, pageSize);
		IPage<IotProductModel> pageList = iotProductModelService.page(page, queryWrapper);
		return Result.OK(pageList);

	}







	@AutoLog(value = "Productmodel-Add")
	@Operation(summary="Productmodel-Add")
//	@RequiresPermissions("manage:wms_iot_product_model:add")
	@PostMapping(value = "/add")
	public Result<String> add(@RequestBody IotProductModel wmsIotProductModel) {
		iotProductModelService.save(wmsIotProductModel);
		return Result.OK("Addsuccess!");
	}







	@AutoLog(value = "Productmodel-Edit")
	@Operation(summary="Productmodel-Edit")
//	@RequiresPermissions("manage:wms_iot_product_model:edit")
	@RequestMapping(value = "/edit", method = {RequestMethod.PUT,RequestMethod.POST})
	public Result<String> edit(@RequestBody IotProductModel wmsIotProductModel) {
		iotProductModelService.updateById(wmsIotProductModel);
		return Result.OK("EditSuccessful!");
	}







	@AutoLog(value = "Productmodel-Pass.idDelete")
	@Operation(summary="Productmodel-Pass.idDelete")
//	@RequiresPermissions("manage:wms_iot_product_model:delete")
	@DeleteMapping(value = "/delete")
	public Result<String> delete(@RequestParam(name="id",required=true) String id) {
		iotProductModelService.removeById(id);
		return Result.OK("Deletesuccessful!");
	}







	@AutoLog(value = "Productmodel-BatchDelete")
	@Operation(summary="Productmodel-BatchDelete")
	@RequiresPermissions("manage:wms_iot_product_model:deleteBatch")
	@DeleteMapping(value = "/deleteBatch")
	public Result<String> deleteBatch(@RequestParam(name="ids",required=true) String ids) {
		this.iotProductModelService.removeByIds(Arrays.asList(ids.split(",")));
		return Result.OK("Batchdeletedsuccessfully!");
	}







 
	@Operation(summary="Productmodel-Pass.idSearch")
	@GetMapping(value = "/queryById")
	public Result<IotProductModel> queryById(@RequestParam(name="id",required=true) String id) {
		IotProductModel wmsIotProductModel = iotProductModelService.getById(id);
		if(wmsIotProductModel==null) {
			return Result.error("Nodatafound");
		}
		return Result.OK(wmsIotProductModel);
	}







//    @RequiresPermissions("manage:wms_iot_product_model:exportXls")
    @RequestMapping(value = "/exportXls")
    public ModelAndView exportXls(HttpServletRequest request, IotProductModel wmsIotProductModel) {
        return super.exportXls(request, wmsIotProductModel, IotProductModel.class, "Productmodel");
    }








//    @RequiresPermissions("manage:wms_iot_product_model:importExcel")
    @RequestMapping(value = "/importExcel", method = RequestMethod.POST)
    public Result<?> importExcel(HttpServletRequest request, HttpServletResponse response) {
        return super.importExcel(request, response, IotProductModel.class);
    }

}
