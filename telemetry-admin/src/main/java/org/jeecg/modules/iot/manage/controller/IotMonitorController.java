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
import org.jeecg.common.system.base.controller.JeecgController;
import org.jeecg.common.system.query.QueryGenerator;
import org.jeecg.modules.iot.manage.entity.IotMonitorConfig;
import org.jeecg.modules.iot.manage.service.IIotMonitorConfigService;
import org.jeecg.modules.iot.manage.vo.MonitorChart;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.Arrays;

/**
 * @Description: MonitorProfile
 * @Author: jeecg-boot
 * @Date: 2025-05-01
 * @Version: V1.0
 */
@Tag(name = "MonitorConfiguration")
@RestController
@RequestMapping("/iot/manage/monitor")
@Slf4j
public class IotMonitorController extends JeecgController<IotMonitorConfig, IIotMonitorConfigService> {
    @Autowired
    private IIotMonitorConfigService iotMonitorConfigService;










 
    @Operation(summary = "MonitorProfile-PageBreakList Query")
    @GetMapping(value = "/list")
    public Result<IPage<MonitorChart>> queryPageList(IotMonitorConfig iotMonitorConfig,
                                               @RequestParam(name = "pageNo", defaultValue = "1") Integer pageNo,
                                               @RequestParam(name = "pageSize", defaultValue = "10") Integer pageSize,
                                               HttpServletRequest req) {
        QueryWrapper<IotMonitorConfig> queryWrapper = QueryGenerator.initQueryWrapper(iotMonitorConfig, req.getParameterMap());
        Page<IotMonitorConfig> page = new Page<>(pageNo, pageSize);
        IPage<MonitorChart> monitorChartPage = iotMonitorConfigService.queryMonitorPoint(iotMonitorConfig, page, queryWrapper);
        return Result.OK(monitorChartPage);
    }







    @AutoLog(value = "MonitorProfile-Add")
    @Operation(summary = "MonitorProfile-Add")
    // @RequiresPermissions("manage:wms_iot_monitor_config:add")
    @PostMapping(value = "/add")
    public Result<String> add(@RequestBody IotMonitorConfig iotMonitorConfig) {
        iotMonitorConfigService.save(iotMonitorConfig);
        return Result.OK("Addsuccess!");
    }







    @AutoLog(value = "MonitorProfile-Edit")
    @Operation(summary = "MonitorProfile-Edit")
    // @RequiresPermissions("manage:wms_iot_monitor_config:edit")
    @RequestMapping(value = "/edit", method = {RequestMethod.PUT, RequestMethod.POST})
    public Result<String> edit(@RequestBody IotMonitorConfig iotMonitorConfig) {
        iotMonitorConfigService.updateById(iotMonitorConfig);
        return Result.OK("EditSuccessful!");
    }







    @AutoLog(value = "MonitorProfile-Pass.idDelete")
    @Operation(summary = "MonitorProfile-Pass.idDelete")
    // @RequiresPermissions("manage:wms_iot_monitor_config:delete")
    @DeleteMapping(value = "/delete")
    public Result<String> delete(@RequestParam(name = "id", required = true) String id) {
        iotMonitorConfigService.removeById(id);
        return Result.OK("Deletesuccessful!");
    }







    @AutoLog(value = "MonitorProfile-BatchDelete")
    @Operation(summary = "MonitorProfile-BatchDelete")
    // @RequiresPermissions("manage:wms_iot_monitor_config:deleteBatch")
    @DeleteMapping(value = "/deleteBatch")
    public Result<String> deleteBatch(@RequestParam(name = "ids", required = true) String ids) {
        this.iotMonitorConfigService.removeByIds(Arrays.asList(ids.split(",")));
        return Result.OK("Batchdeletedsuccessfully!");
    }







 
    @Operation(summary = "MonitorProfile-Pass.idSearch")
    @GetMapping(value = "/queryById")
    public Result<IotMonitorConfig> queryById(@RequestParam(name = "id", required = true) String id) {
        IotMonitorConfig iotMonitorConfig = iotMonitorConfigService.getById(id);
        if (iotMonitorConfig == null) {
            return Result.error("Nodatafound");
        }
        return Result.OK(iotMonitorConfig);
    }







    @RequiresPermissions("manage:wms_iot_monitor_config:exportXls")
    @RequestMapping(value = "/exportXls")
    public ModelAndView exportXls(HttpServletRequest request, IotMonitorConfig iotMonitorConfig) {
        return super.exportXls(request, iotMonitorConfig, IotMonitorConfig.class, "MonitorProfile");
    }








    @RequiresPermissions("manage:wms_iot_monitor_config:importExcel")
    @RequestMapping(value = "/importExcel", method = RequestMethod.POST)
    public Result<?> importExcel(HttpServletRequest request, HttpServletResponse response) {
        return super.importExcel(request, response, IotMonitorConfig.class);
    }

}
