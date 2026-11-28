package org.jeecg.modules.iot.manage.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.jeecg.common.api.vo.Result;
import org.jeecg.common.constant.CommonConstant;
import org.jeecg.modules.iot.manage.dto.dashboard.WorkbenchDashboard;
import org.jeecg.modules.iot.manage.service.IIotWorkbenchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

/**
 * Workstationinterface
 *
 * @author muht
 * @create 2025/5/13 13:57
 */
@Tag(name = "Workstation")
@Slf4j
@RestController
@RequestMapping("/iot/manage/workbench")
public class IotWorkbenchController {

    @Autowired
    private IIotWorkbenchService workbenchService;




    @Operation(summary = "Workstationdashboard")
    @GetMapping("/dashboard")
    public Result<WorkbenchDashboard> getDashboard(HttpServletRequest request) {
 
        String warehouseCodes = request.getHeader(CommonConstant.WAREHOUSE_ID);
        if(StringUtils.isEmpty(warehouseCodes)){
            return Result.error("Pleaseselect therepository.");
        }
        WorkbenchDashboard dashboard = workbenchService.getDashboard(warehouseCodes);
        return Result.OK(dashboard);
    }




    @GetMapping("/exportXls/productRatio")
    public ModelAndView exportXlsProductRatio(HttpServletRequest request) {
        return workbenchService.exportXlsProductRatio(request);
    }
}
