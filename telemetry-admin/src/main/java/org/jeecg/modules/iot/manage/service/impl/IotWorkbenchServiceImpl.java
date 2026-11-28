package org.jeecg.modules.iot.manage.service.impl;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.jeecg.modules.iot.base.mqtt.constant.AlertLevelEnum;
import org.jeecg.modules.iot.base.mqtt.constant.EnableEnum;
import org.jeecg.modules.iot.base.mqtt.constant.ProcessStatusEnum;
import org.jeecg.modules.iot.base.mqtt.constant.RedisConst;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.apache.shiro.SecurityUtils;
import org.jeecg.common.config.TenantContext;
import org.jeecg.common.system.vo.LoginUser;
import org.jeecg.common.util.RedisUtil;
import org.jeecg.config.JeecgBaseConfig;
import org.jeecg.modules.iot.manage.constant.DeviceStatusEnum;
import org.jeecg.modules.iot.manage.dto.dashboard.*;
import org.jeecg.modules.iot.manage.entity.IotAlertLog;
import org.jeecg.modules.iot.manage.entity.IotDevice;
import org.jeecg.modules.iot.manage.entity.IotProduct;
import org.jeecg.modules.iot.manage.mapper.IotAlertLogMapper;
import org.jeecg.modules.iot.manage.mapper.IotDeviceMapper;
import org.jeecg.modules.iot.manage.mapper.IotProductMapper;
import org.jeecg.modules.iot.manage.service.IIotWorkbenchService;
import org.jeecg.modules.iot.manage.service.IWarehouseService;
import org.jeecgframework.poi.excel.def.NormalExcelConstants;
import org.jeecgframework.poi.excel.entity.ExportParams;
import org.jeecgframework.poi.excel.view.JeecgEntityExcelView;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.web.servlet.ModelAndView;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author muht
 * @create 2025/5/13 15:26
 */
@Slf4j
@Service
public class IotWorkbenchServiceImpl implements IIotWorkbenchService {

    @Autowired
    private IotProductMapper productMapper;

    @Autowired
    private IotDeviceMapper deviceMapper;

    @Autowired
    private IotAlertLogMapper alertLogMapper;

    @Autowired
    private RedisUtil redisUtil;

    @Resource
    private JeecgBaseConfig jeecgBaseConfig;

    @Autowired
    private IWarehouseService warehouseService;

    @Override
    public WorkbenchDashboard getDashboard(String warehouseCodes) {
        WorkbenchDashboard dashboard = new WorkbenchDashboard();
 
        DashboardContext context = this.initContext(warehouseCodes);
 
        List<ProductRatio> productRatios = this.getProductRatios(context.getWarehouseCodeList(), false);
        dashboard.setProductRatios(productRatios);
 
        List<IotAlertLog> unsolvedAlertLogs = new ArrayList<>();
 
        List<IotAlertLog> latest7DaysAlertLogs = new ArrayList<>();
        if (!CollectionUtils.isEmpty(context.getAlertLogs())) {
            List<IotAlertLog> alertLogs = context.getAlertLogs();
            unsolvedAlertLogs = alertLogs.stream()
                    .filter(alert -> ProcessStatusEnum.UNSOLVED.getValue().equals(alert.getProcessStatus()))
                    .collect(Collectors.toList());
            latest7DaysAlertLogs = alertLogs.stream()
                    .filter(alert -> (LocalDateTimeUtil.of(alert.getAlertTime()).isAfter(LocalDateTime.now().minusDays(7))))
                    .collect(Collectors.toList());
        }

 
        Map<String, List<IotAlertLog>> deviceAlertLogsMap = unsolvedAlertLogs.stream()
                .collect(Collectors.groupingBy(alert -> alert.getDeviceCode()));

 
        CounterInfo counterInfo = new CounterInfo();
        counterInfo.setProductCount(context.getProductMap().size());
        counterInfo.setDeviceCount((int) context.getDeviceMap().values().stream()
                .filter(d -> EnableEnum.YES.getValue().equals(d.getIsEnable())).count());
        counterInfo.setAlertDeviceCount(deviceAlertLogsMap.size());
        counterInfo.setCurrentAlertCount(unsolvedAlertLogs.size());
        counterInfo.setLast7DaysAlertCount(latest7DaysAlertLogs.size());
        dashboard.setCounterInfo(counterInfo);

 
        List<AlertRank> alertRanks = this.getAlertRanks(context);
        dashboard.setAlertRanks(alertRanks);

 
        DeviceDistribution deviceDistribution = this.getDeviceDistribution(context);
        dashboard.setDeviceDistribution(deviceDistribution);

 
        DeviceAlertInfo deviceAlertInfo = this.getDeviceAlertInfo(context);
        dashboard.setDeviceAlertInfo(deviceAlertInfo);

        return dashboard;
    }

    @Override
    public ModelAndView exportXlsProductRatio(HttpServletRequest request) {
        String title = "Distribution ofproducts";
        List<String> warehouseCodes = warehouseService.getWarehouseCodes(null);
        List<ProductRatio> allProductRatios = this.getProductRatios(warehouseCodes, true);
        LoginUser sysUser = (LoginUser) SecurityUtils.getSubject().getPrincipal();
        log.info("sysUser={}", JSON.toJSONString(sysUser));

        ModelAndView mv = new ModelAndView(new JeecgEntityExcelView());
 
        mv.addObject(NormalExcelConstants.FILE_NAME, title);
        mv.addObject(NormalExcelConstants.CLASS, ProductRatio.class);
        ExportParams exportParams = new ExportParams(title + "Report", "", title);
        exportParams.setImageBasePath(jeecgBaseConfig.getPath().getUpload());
        mv.addObject(NormalExcelConstants.PARAMS, exportParams);
        mv.addObject(NormalExcelConstants.DATA_LIST, allProductRatios);

        return mv;
    }






    private DashboardContext initContext(String warehouseCodes) {
 
        List<String> warehouseCodeList = warehouseService.getWarehouseCodes(warehouseCodes);
        log.info("List ofrepositorycodesownedby theuser{}", warehouseCodeList);

 
        List<IotDevice> devices = deviceMapper.selectList(new LambdaQueryWrapper<IotDevice>()
                .in(IotDevice::getWarehouseCode, warehouseCodeList));
 
        List<String> deviceCodes = devices.stream().map(IotDevice::getDeviceCode).collect(Collectors.toList());

 
        List<IotProduct> products = productMapper.selectList(new LambdaQueryWrapper<IotProduct>())
                .stream()
                .filter(p -> devices.stream()
                        .map(IotDevice::getProductCode)
                        .collect(Collectors.toSet())
                        .contains(p.getProductCode()))
                .collect(Collectors.toList());

        Map<Object, Object> deviceStatusTable = redisUtil.hmget(RedisConst.DEVICE_STATUS_TABLE_KEY);
 
        devices.stream().forEach(d -> {
            if (EnableEnum.NO.getValue().equals(d.getIsEnable())) {
                d.setDeviceStatus(DeviceStatusEnum.DISABLE.getStatus());
            } else {
                Integer status = (Integer) deviceStatusTable.get(d.getDeviceCode());
                if (Objects.nonNull(status)) {
                    d.setDeviceStatus(status);
                }
            }
        });

        DashboardContext dashboardContext = new DashboardContext(products, devices);
        dashboardContext.setWarehouseCodeList(warehouseCodeList);
//        dashboardContext.setOrgCodes(warehouseCodeList);
        List<IotAlertLog> alertLogs = new ArrayList<>();
 
 
        if (!CollectionUtils.isEmpty(deviceCodes)) {
             alertLogs = alertLogMapper.selectList(new LambdaQueryWrapper<IotAlertLog>()
                    .in(IotAlertLog::getDeviceCode, deviceCodes)
                    .and(QueryWrapper -> QueryWrapper
                            .eq(IotAlertLog::getProcessStatus, ProcessStatusEnum.UNSOLVED.getValue())
                            .or(qw -> qw.gt(IotAlertLog::getAlertTime, LocalDateTime.now().minusDays(15)))));
        }

        dashboardContext.setAlertLogs(alertLogs);

        return dashboardContext;
    }






    private List<ProductRatio> getProductRatios(List<String> warehouseCodes, boolean getAllData) {
        List<ProductRatio> allProductRatioList = productMapper.selectProductRatio(warehouseCodes);
        if (CollectionUtils.isEmpty(allProductRatioList)) {
            return List.of();
        }

        List<ProductRatio> top10 = allProductRatioList.stream()
                .sorted(Comparator.comparing(ProductRatio::getDeviceCount, Comparator.reverseOrder()))
                .limit(10)
                .collect(Collectors.toList());

 
        if (getAllData) {
            return allProductRatioList.stream()
                    .sorted(Comparator.comparing(ProductRatio::getDeviceCount, Comparator.reverseOrder()))
                    .collect(Collectors.toList());
        }

        if (allProductRatioList.size() > 10) {
            Set<String> top10ProductCodes = top10.stream().map(ProductRatio::getProductCode).collect(Collectors.toSet());
            int totalCount = allProductRatioList.stream()
                    .mapToInt(ProductRatio::getDeviceCount)
                    .sum();
 
            int otherDeviceCount = allProductRatioList.stream()
                    .filter(p -> !top10ProductCodes.contains(p.getProductCode()))
                    .mapToInt(ProductRatio::getDeviceCount)
                    .sum();

            Double otherRatio = Double.valueOf(otherDeviceCount) / totalCount;
            String format = String.format("%.2f", otherRatio * 100);
            ProductRatio otherRatioDto = new ProductRatio("Other", "other", otherDeviceCount, format);
            top10.add(otherRatioDto);
        }

        return top10;
    }







    private List<AlertRank> getAlertRanks(DashboardContext context) {
        Map<String, List<IotAlertLog>> deviceAlertLogsMap = context.getDeviceAlertLogMap();
        if (CollectionUtils.isEmpty(deviceAlertLogsMap)) {
            return List.of();
        }

 
        final int days = 7, prevDays = 14;
 
        Map<String, Long> past7DaysAlertCountMap = deviceAlertLogsMap.entrySet().stream()
                .collect(Collectors.toMap(e -> e.getKey(), e -> e.getValue().stream()
                        .filter(alert -> LocalDateTimeUtil.of(alert.getAlertTime()).isAfter(LocalDateTime.now().minusDays(days)))
                        .count()));

 
        List<AlertRank> topFive = past7DaysAlertCountMap.entrySet()
                .stream()
                .filter(e -> e.getValue() > 0)
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .limit(5)
                .map(e -> {
 
                    AlertRank alertRank = new AlertRank();
                    alertRank.setDeviceCode(e.getKey());
                    alertRank.setDeviceName(context.getDeviceMap().get(e.getKey()).getDeviceName());
                    alertRank.setAlertCount(e.getValue());
                    return alertRank;
                }).collect(Collectors.toList());

 
        for (int i = 0; i < topFive.size(); i++) {
            AlertRank rank = topFive.get(i);
            List<IotAlertLog> alertLogs = deviceAlertLogsMap.get(rank.getDeviceCode());
 
            long prevAlertCount = alertLogs.stream()
                    .filter(alert -> {
                        LocalDateTime alertTime = LocalDateTimeUtil.of(alert.getAlertTime());
                        return alertTime.isAfter(LocalDateTime.now().minusDays(prevDays))
                                && alertTime.isBefore(LocalDateTime.now().minusDays(days));
                    }).count();
            Long past7DaysAlertCount = past7DaysAlertCountMap.get(rank.getDeviceCode());
            rank.setRankNo(i + 1);
            rank.setPrevDiff(past7DaysAlertCount - prevAlertCount);
        }

        return topFive;
    }







    private DeviceDistribution getDeviceDistribution(DashboardContext context) {
 
        DeviceDistribution deviceDistribution = new DeviceDistribution();
 
        String warehouseName = context.getDeviceMap().values().stream()
                .filter(device -> Objects.nonNull(device.getWarehouseName()))
                .findAny()
                .orElse(new IotDevice())
                .getWarehouseName();
        deviceDistribution.setWarehouseName(Optional.ofNullable(warehouseName).orElse("wmsWarehouse"));
        deviceDistribution.setProductCount(context.getProductMap().size());
        deviceDistribution.setDeviceCount(context.getDeviceMap().size());
        deviceDistribution.setAlertCount(context.getAlertLogs().size());
        deviceDistribution.setProductDevicesList(new ArrayList<>());

 
        Map<String, IotDevice> deviceMap = context.getDeviceMap();
        Map<String, List<IotDevice>> productDevicesMap = deviceMap.values().stream()
                .collect(Collectors.groupingBy(IotDevice::getProductCode));

        productDevicesMap.entrySet().stream().forEach(e -> {
            String productCode = e.getKey();
            List<IotDevice> devices = e.getValue();

            DeviceDistribution.ProductDevices productDevices = new DeviceDistribution.ProductDevices();
            productDevices.setProductName(context.getProductMap().get(productCode).getProductName());
            productDevices.setDevices(new ArrayList<>());
 
            devices.forEach(d -> {
                DeviceDistribution.DeviceInfo deviceInfo = new DeviceDistribution.DeviceInfo();
                deviceInfo.setDeviceName(d.getDeviceName());
                deviceInfo.setStatusName(DeviceStatusEnum.getByStatus(d.getDeviceStatus()).getStatusName());
                deviceInfo.setAlertStatus("Normal");
 
                if (context.getDeviceAlertLogMap().containsKey(d.getDeviceCode())) {
                    boolean present = context.getDeviceAlertLogMap().get(d.getDeviceCode()).stream().filter(alert ->
                            ProcessStatusEnum.UNSOLVED.getValue().equals(alert.getProcessStatus())
                    ).findAny().isPresent();
                    deviceInfo.setAlertStatus(present ? "Call thepolice." : "Normal");
                }
                productDevices.getDevices().add(deviceInfo);
            });
            deviceDistribution.getProductDevicesList().add(productDevices);
        });

        return deviceDistribution;
    }







    private DeviceAlertInfo getDeviceAlertInfo(DashboardContext context) {
        DeviceAlertInfo deviceAlertInfo = new DeviceAlertInfo();
 
        List<IotAlertLog> unsolvedAlerts = context.getAlertLogs().stream()
                .filter(alert -> ProcessStatusEnum.UNSOLVED.getValue().equals(alert.getProcessStatus()))
                .collect(Collectors.toList());

        Double total = Double.valueOf(unsolvedAlerts.size());

        Map<String, List<IotAlertLog>> levelMap = unsolvedAlerts.stream()
                .collect(Collectors.groupingBy(alert -> alert.getAlertLevel()));

        List<IotAlertLog> emerAlerts = Optional.ofNullable(levelMap.get(AlertLevelEnum.CRIT.getLevel())).orElse(List.of());
        List<IotAlertLog> warnAlerts = Optional.ofNullable(levelMap.get(AlertLevelEnum.WARN.getLevel())).orElse(List.of());
        List<IotAlertLog> generalAlerts = Optional.ofNullable(levelMap.get(AlertLevelEnum.GENERAL.getLevel())).orElse(List.of());

        deviceAlertInfo.setEmerCount(emerAlerts.size());
        deviceAlertInfo.setEmerRatio(total.equals(0.0) ? 0.0 : emerAlerts.size() / total * 100);
        deviceAlertInfo.setWarnCount(warnAlerts.size());
        deviceAlertInfo.setWarnRatio(total.equals(0.0) ? 0.0 : warnAlerts.size() / total * 100);
        deviceAlertInfo.setGeneralCount(generalAlerts.size());
        deviceAlertInfo.setGeneralRatio(total.equals(0.0) ? 0.0 : generalAlerts.size() / total * 100);
        deviceAlertInfo.setAlertLogs(new ArrayList<>());

        unsolvedAlerts.stream()
                .sorted(Comparator.comparing((IotAlertLog a) -> a.getAlertTime().getTime()).reversed())
                .forEach(alert -> {
                    DeviceAlertInfo.AlertLogInfo alertInfo = new DeviceAlertInfo.AlertLogInfo();
                    alertInfo.setId(alert.getId());
                    alertInfo.setRuleName(alert.getRuleName());
                    alertInfo.setAlertLevel(alert.getAlertLevel());
                    alertInfo.setDeviceName(alert.getDeviceName());
                    alertInfo.setAlertTime(DateUtil.format(alert.getAlertTime(), DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
                    deviceAlertInfo.getAlertLogs().add(alertInfo);
                });

        return deviceAlertInfo;
    }
}
