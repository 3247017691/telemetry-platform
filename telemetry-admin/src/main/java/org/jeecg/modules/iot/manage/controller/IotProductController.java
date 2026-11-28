package org.jeecg.modules.iot.manage.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.jeecg.common.api.vo.Result;
import org.jeecg.common.aspect.annotation.AutoLog;
import org.jeecg.common.config.TenantContext;
import org.jeecg.common.constant.TenantConstant;
import org.jeecg.common.system.base.controller.JeecgController;
import org.jeecg.common.system.query.QueryGenerator;
import org.jeecg.modules.iot.manage.entity.IotProduct;
import org.jeecg.modules.iot.manage.service.IIotProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.Arrays;

 /**
 * @Description: List ofequipmentproducts
 * @Author: jeecg-boot
 * @Date:   2025-04-24
 * @Version: V1.0
 */
@Tag(name="Productmanagement")
@RestController
@RequestMapping("/iot/manage/product")
@Slf4j
public class IotProductController extends JeecgController<IotProduct, IIotProductService> {
	@Autowired
	private IIotProductService iotProductService;










	@AutoLog(value = "List ofequipmentproducts-PageBreakList Query")
	@Operation(summary="List ofequipmentproducts-PageBreakList Query")
	@GetMapping(value = "/list")
	public Result<IPage<IotProduct>> queryPageList(IotProduct iotProduct,
								   @RequestParam(name="pageNo", defaultValue="1") Integer pageNo,
								   @RequestParam(name="pageSize", defaultValue="10") Integer pageSize,
								   HttpServletRequest req) {
        QueryWrapper<IotProduct> queryWrapper = QueryGenerator.initQueryWrapper(iotProduct, req.getParameterMap());
		String tenant = TenantContext.getTenant();
		Page<IotProduct> page = new Page<>(pageNo, pageSize);
		IPage<IotProduct> pageList = iotProductService.page(page, queryWrapper);
		return Result.OK(pageList);
	}







	@AutoLog(value = "List ofequipmentproducts-Add")
	@Operation(summary="List ofequipmentproducts-Add")
//	@RequiresPermissions("manage:wms_iot_product:add")
	@PostMapping(value = "/add")
	public Result<String> add(@RequestBody IotProduct iotProduct) {
		iotProductService.save(iotProduct);
		return Result.OK("Addsuccess!");
	}







	@AutoLog(value = "List ofequipmentproducts-Edit")
	@Operation(summary="List ofequipmentproducts-Edit")
//	@RequiresPermissions("manage:wms_iot_product:edit")
	@RequestMapping(value = "/edit", method = {RequestMethod.PUT,RequestMethod.POST})
	public Result<String> edit(@RequestBody IotProduct iotProduct) {
		iotProductService.updateById(iotProduct);
		return Result.OK("EditSuccessful!");
	}







	@AutoLog(value = "List ofequipmentproducts-Pass.idDelete")
	@Operation(summary="List ofequipmentproducts-Pass.idDelete")
//	@RequiresPermissions("manage:wms_iot_product:delete")
	@DeleteMapping(value = "/delete")
	public Result<String> delete(@RequestParam(name="id") String id) {
		iotProductService.removeById(id);
		return Result.OK("Deletesuccessful!");
	}







	@AutoLog(value = "List ofequipmentproducts-BatchDelete")
	@Operation(summary="List ofequipmentproducts-BatchDelete")
//	@RequiresPermissions("manage:wms_iot_product:deleteBatch")
	@DeleteMapping(value = "/deleteBatch")
	public Result<String> deleteBatch(@RequestParam(name="ids",required=true) String ids) {
		this.iotProductService.removeByIds(Arrays.asList(ids.split(",")));
		return Result.OK("Batchdeletedsuccessfully!");
	}







 
	@Operation(summary="List ofequipmentproducts-Pass.idSearch")
	@GetMapping(value = "/queryById")
	public Result<IotProduct> queryById(@RequestParam(name="id",required=true) String id) {
		IotProduct iotProduct = iotProductService.getById(id);
		if(iotProduct==null) {
			return Result.error("Nodatafound");
		}
		return Result.OK(iotProduct);
	}







    @RequiresPermissions("manage:wms_iot_product:exportXls")
    @RequestMapping(value = "/exportXls")
    public ModelAndView exportXls(HttpServletRequest request, IotProduct iotProduct) {
        return super.exportXls(request, iotProduct, IotProduct.class, "List ofequipmentproducts");
    }








//    @RequiresPermissions("manage:wms_iot_product:importExcel")
    @RequestMapping(value = "/importExcel", method = RequestMethod.POST)
    public Result<?> importExcel(HttpServletRequest request, HttpServletResponse response) {
        return super.importExcel(request, response, IotProduct.class);
    }

}
