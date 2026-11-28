package org.jeecg.modules.iot.manage.vo;

import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * MonitorChartObject
 *
 * @author muht
 * @date 2025/5/2 07:51
 */
@Data
@Accessors(chain = true)
public class MonitorChart {



    private String id;



    private String productCode;



    private String productName;



    private String deviceCode;



    private String deviceName;



    private String deviceWithWarehouseName;



    private String modelCode;



    private String modelName;



    private String unit;



    private List<MonitorPoint> points;
}
