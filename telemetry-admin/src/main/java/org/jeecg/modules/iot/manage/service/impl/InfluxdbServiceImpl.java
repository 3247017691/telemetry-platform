package org.jeecg.modules.iot.manage.service.impl;

import com.influxdb.client.InfluxDBClient;
import com.influxdb.client.QueryApi;
import com.influxdb.query.FluxRecord;
import com.influxdb.query.FluxTable;
import lombok.extern.slf4j.Slf4j;
import org.jeecg.modules.iot.base.config.InfluxdbConfig;
import org.jeecg.modules.iot.manage.dto.DeviceLatestData;
import org.jeecg.modules.iot.manage.entity.InfluxQueryHelper;
import org.jeecg.modules.iot.manage.entity.IotDevice;
import org.jeecg.modules.iot.manage.service.IInfluxdbService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.List;

/**
 * @author muht
 * @create 2025/5/5 15:50
 */
@Slf4j
@Component
public class InfluxdbServiceImpl implements IInfluxdbService {

    @Autowired
    private InfluxDBClient influxDBClient;

    @Autowired
    private InfluxdbConfig influxdbConfig;







    @Override
    public List<DeviceLatestData> queryDeviceLatestData(String deviceCode, String productCode) {
        QueryApi queryApi = influxDBClient.getQueryApi();

 
        InfluxQueryHelper influxQueryHelper = new InfluxQueryHelper(influxdbConfig.getBucket(),productCode, deviceCode, null);
        influxQueryHelper.setStart("-30d");
        String flux = influxQueryHelper.getFlux();

        List<FluxTable> tables = queryApi.query(flux);
        log.info("Thedata on theequipmentindicator isavailable forconsultation.{}", tables);

        List<DeviceLatestData> deviceLatestDataList = new ArrayList<>();
 
        for (FluxTable dataRecordsTable : tables) {
            List<FluxRecord> records = dataRecordsTable.getRecords();
 
            FluxRecord latestData = records.get(records.size() - 1);
            DeviceLatestData deviceLatestData =
                    new DeviceLatestData(latestData.getField(), latestData.getValue(), latestData.getTime().getEpochSecond());
            deviceLatestDataList.add(deviceLatestData);
        }

        return deviceLatestDataList;
    }

    @Override
    public List<FluxRecord> queryHistoryDatas(IotDevice device, String modelCode, Integer pageNo, Integer pageSize) {
        QueryApi queryApi = influxDBClient.getQueryApi();
        InfluxQueryHelper influxQueryHelper = new InfluxQueryHelper(influxdbConfig.getBucket(),device.getProductCode(), device.getDeviceCode(), modelCode);
        influxQueryHelper.setStart("-30d");
        List<FluxTable> datasTable = queryApi.query(influxQueryHelper.getFlux());
        if (CollectionUtils.isEmpty(datasTable)) {
            return List.of();
        }
        return datasTable.get(0).getRecords();
    }
}
