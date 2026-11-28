package org.jeecg.modules.iot.manage.service.impl;

import lombok.extern.slf4j.Slf4j;
import org.apache.shiro.SecurityUtils;
import org.jeecg.common.system.vo.LoginUser;
import org.jeecg.modules.iot.manage.mapper.IotWarehousesMapper;
import org.jeecg.modules.iot.manage.service.IWarehouseService;
import org.jeecg.modules.system.entity.SysDepart;
import org.jeecg.modules.system.service.ISysDepartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author muht
 * @create 2025/6/13 16:32
 */
@Slf4j
@Service
public class WarehouseServiceImpl implements IWarehouseService {

    @Autowired
    private ISysDepartService departService;

    @Autowired
    private IotWarehousesMapper iotWarehousesMapper;

    @Override
    public List<String> getWarehouseCodes(String specifiedWarehouseCodes) {
 
        if (StringUtils.hasText(specifiedWarehouseCodes)) {
            return Arrays.stream(specifiedWarehouseCodes.split(",")).collect(Collectors.toList());
        }

 
        LoginUser user = (LoginUser) SecurityUtils.getSubject().getPrincipal();
        List<SysDepart> warehouses = departService.queryUserDeparts(user.getId());

        if (CollectionUtils.isEmpty(warehouses)) {
            log.info("Userhas norepository!");
 
            return List.of("null");
        }

 
//        if (CollectionUtils.isEmpty(warehouses)) {
 
//            List<WmsWarehouses> tenantWarehouses = iotWarehousesMapper.selectList(new LambdaQueryWrapper<WmsWarehouses>()
//                    .eq(WmsWarehouses::getTenantId, TenantContext.getTenant()));
//
 
//            if (CollectionUtils.isEmpty(tenantWarehouses)) {
//                return List.of("null");
//            }
//            return tenantWarehouses.stream().map(WmsWarehouses::getWarehouseCode).collect(Collectors.toList());
//        }

        return warehouses.stream().map(d -> d.getOrgCode()).toList();
    }
}
