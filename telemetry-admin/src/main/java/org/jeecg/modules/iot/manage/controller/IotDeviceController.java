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
import org.jeecg.common.constant.DataBaseConstant;
import org.jeecg.common.constant.TenantConstant;
import org.jeecg.common.system.base.controller.JeecgController;
import org.jeecg.common.system.query.QueryGenerator;
import org.jeecg.modules.iot.manage.dto.CtrlDeviceReq;
import org.jeecg.modules.iot.manage.dto.DeviceHistoryData;
import org.jeecg.modules.iot.manage.entity.IotDevice;
import org.jeecg.modules.iot.manage.service.IIotDeviceService;
import org.jeecg.modules.iot.manage.service.IWarehouseService;
import org.jeecg.modules.iot.manage.vo.DeviceFieldModel;
import org.jeecg.modules.iot.manage.vo.DeviceServiceModel;
import org.jeecg.modules.iot.manage.vo.IotDeviceDetail;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.Arrays;
import java.util.List;

/**
 * @Description: DeviceTable
 * @Author: jeecg-boot
 * @Date: 2025-04-24
 * @Version: V1.0
 */
@Tag(name = "Equipmentmanagement")
@RestController
@RequestMapping("/iot/manage/device")
@Slf4j
public class IotDeviceController extends JeecgController<IotDevice, IIotDeviceService> {
    @Autowired
    private IIotDeviceService iotDeviceService;

    @Autowired
    private IWarehouseService warehouseService;










 
    @Operation(summary = "DeviceTable-PageBreakList Query")
    @GetMapping(value = "/list")
    public Result<IPage<IotDevice>> queryPageList(IotDevice iotDevice,
                                                  @RequestParam(name = "pageNo", defaultValue = "1") Integer pageNo,
                                                  @RequestParam(name = "pageSize", defaultValue = "10") Integer pageSize,
                                                  HttpServletRequest req) {
        QueryWrapper<IotDevice> queryWrapper = QueryGenerator.initQueryWrapper(iotDevice, req.getParameterMap());
        List<String> warehouseCodes = warehouseService.getWarehouseCodes(iotDevice.getWarehouseCodes());
        if (StringUtils.hasText(iotDevice.getDeviceName())) {
            queryWrapper.like("device_name", iotDevice.getDeviceName());
        }
        Page<IotDevice> page = new Page<>(pageNo, pageSize);
        IPage<IotDevice> pageList = iotDeviceService.page(page, queryWrapper);
        return Result.OK(pageList);
    }







    @AutoLog(value = "DeviceTable-Add")
    @Operation(summary = "DeviceTable-Add")
//	@RequiresPermissions("manage:wms_iot_device:add")
    @PostMapping(value = "/add")
    public Result<String> add(@RequestBody IotDevice iotDevice) {
        iotDeviceService.save(iotDevice);
        return Result.OK("Addsuccess!");
    }







    @AutoLog(value = "DeviceTable-Edit")
    @Operation(summary = "DeviceTable-Edit")
//	@RequiresPermissions("manage:wms_iot_device:edit")
    @RequestMapping(value = "/edit", method = {RequestMethod.PUT, RequestMethod.POST})
    public Result<String> edit(@RequestBody IotDevice iotDevice) {
        iotDeviceService.updateById(iotDevice);
        return Result.OK("EditSuccessful!");
    }







    @AutoLog(value = "DeviceTable-Pass.idDelete")
    @Operation(summary = "DeviceTable-Pass.idDelete")
//    @RequiresPermissions("manage:wms_iot_device:delete")
    @DeleteMapping(value = "/delete")
    public Result<String> delete(@RequestParam(name = "id", required = true) String id) {
        iotDeviceService.removeById(id);
        return Result.OK("Deletesuccessful!");
    }







    @AutoLog(value = "DeviceTable-BatchDelete")
    @Operation(summary = "DeviceTable-BatchDelete")
    @RequiresPermissions("manage:wms_iot_device:deleteBatch")
    @DeleteMapping(value = "/deleteBatch")
    public Result<String> deleteBatch(@RequestParam(name = "ids", required = true) String ids) {
        this.iotDeviceService.removeByIds(Arrays.asList(ids.split(",")));
        return Result.OK("Batchdeletedsuccessfully!");
    }







 
    @Operation(summary = "DeviceTable-Pass.idSearch")
    @GetMapping(value = "/queryById")
    public Result<IotDeviceDetail> queryById(@RequestParam(name = "id", required = true) String id) {
        IotDeviceDetail iotDevice = iotDeviceService.getDetailById(id);
        if (iotDevice == null) {
            return Result.error("Nodatafound");
        }
        return Result.OK(iotDevice);
    }






    @Operation(summary = "QueryDevicePropertiesModel")
    @GetMapping(value = "/queryFields")
    public Result<IPage<DeviceFieldModel>> queryDeviceFields(@RequestParam(name = "id") String id,
                                                             @RequestParam(name = "name", required = false) String name,
                                                             @RequestParam(name = "pageNo", defaultValue = "1") Integer pageNo,
                                                             @RequestParam(name = "pageSize", defaultValue = "10") Integer pageSize) {
        IPage<DeviceFieldModel> page = iotDeviceService.queryDeviceFieldsPage(id, name, pageNo, pageSize);
        return Result.OK(page);
    }










    @Operation(summary = "Queryequipmentservicemodel")
    @GetMapping(value = "/queryServices")
    public Result<IPage<DeviceServiceModel>> queryDeviceServices(@RequestParam(name = "id") String id,
                                                                 @RequestParam(name = "name", required = false) String name,
                                                                 @RequestParam(name = "pageNo", defaultValue = "1") Integer pageNo,
                                                                 @RequestParam(name = "pageSize", defaultValue = "10") Integer pageSize) {
        IPage<DeviceServiceModel> page = iotDeviceService.queryDeviceServicesPage(id, name, pageNo, pageSize);
        return Result.OK(page);
    }





    @GetMapping(value = "/data/history")
    public Result<IPage<DeviceHistoryData>> queryHistoryData(
            @RequestParam(name = "id") String id,
            @RequestParam(name = "modelCode") String modelCode,
            @RequestParam(name = "pageNo", defaultValue = "1") Integer pageNo,
            @RequestParam(name = "pageSize", defaultValue = "10") Integer pageSize) {
        IPage<DeviceHistoryData> pageList = iotDeviceService.queryHistoryData(id, modelCode, pageNo, pageSize);
        return Result.OK(pageList);
    }







//    @RequiresPermissions("manage:wms_iot_device:exportXls")
    @RequestMapping(value = "/exportXls")
    public ModelAndView exportXls(HttpServletRequest request, IotDevice iotDevice) {
        return super.exportXls(request, iotDevice, IotDevice.class, "DeviceTable");
    }








//    @RequiresPermissions("manage:wms_iot_device:importExcel")
    @RequestMapping(value = "/importExcel", method = RequestMethod.POST)
    public Result<?> importExcel(HttpServletRequest request, HttpServletResponse response) {
        return super.importExcel(request, response, IotDevice.class);
    }






    @PostMapping(value = "/ctrl")
    public Result<?> ctrlDevice(@RequestBody CtrlDeviceReq ctrlDeviceReq) {
        String res = iotDeviceService.ctrlDevice(ctrlDeviceReq);
        return Result.OK(res);
    }
}
