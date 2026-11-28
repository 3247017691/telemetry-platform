package org.jeecg.modules.iot.manage.dto.dashboard;

import lombok.Data;
import org.jeecg.modules.iot.manage.entity.IotAlertLog;
import org.jeecg.modules.iot.manage.entity.IotDevice;
import org.jeecg.modules.iot.manage.entity.IotProduct;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Workstationhandlescontext
 *
 * @author muht
 * @create 2025/5/15 10:48
 */
@Data
public class DashboardContext {



    private List<String> warehouseCodeList;




    private Map<String, IotProduct> productMap;




    private Map<String, IotDevice> deviceMap;



    private List<IotAlertLog> alertLogs;




    private Map<String, List<IotAlertLog>> deviceAlertLogMap;







    public DashboardContext(List<IotProduct> products, List<IotDevice> devices) {
        this.productMap = Optional.ofNullable(products).orElse(new ArrayList<>()).stream()
                .collect(Collectors.toMap(p -> p.getProductCode(), p -> p));
        this.deviceMap = Optional.ofNullable(devices).orElse(new ArrayList<>()).stream()
                .collect(Collectors.toMap(d -> d.getDeviceCode(), p -> p));
    }

    public void setAlertLogs(List<IotAlertLog> alertLogs) {
        this.setDeviceAlertLogMap(alertLogs);
    }

    private void setDeviceAlertLogMap(List<IotAlertLog> alertLogs) {
        this.alertLogs = Optional.ofNullable(alertLogs).orElse(new ArrayList<>());
        this.deviceAlertLogMap = Optional.ofNullable(alertLogs).orElse(new ArrayList<>()).stream().collect(Collectors.groupingBy(IotAlertLog::getDeviceCode));
    }
}
