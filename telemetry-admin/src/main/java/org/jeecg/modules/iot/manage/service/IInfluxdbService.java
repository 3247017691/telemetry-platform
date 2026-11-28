package org.jeecg.modules.iot.manage.service;

import com.influxdb.query.FluxRecord;
import org.jeecg.modules.iot.manage.dto.DeviceHistoryData;
import org.jeecg.modules.iot.manage.dto.DeviceLatestData;
import org.jeecg.modules.iot.manage.entity.IotDevice;

import java.util.List;

/**
 * Timeseriesdatabaseservices
 *
 * @author muht
 * @create 2025/5/5 15:49
 */
public interface IInfluxdbService {







    List<DeviceLatestData> queryDeviceLatestData(String deviceCode, String productCode);









    List<FluxRecord> queryHistoryDatas(IotDevice device, String modelCode, Integer pageNo, Integer pageSize);
}
