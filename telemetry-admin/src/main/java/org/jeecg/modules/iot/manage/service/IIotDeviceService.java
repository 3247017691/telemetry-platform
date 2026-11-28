package org.jeecg.modules.iot.manage.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import org.jeecg.modules.iot.manage.dto.CtrlDeviceReq;
import org.jeecg.modules.iot.manage.dto.DeviceHistoryData;
import org.jeecg.modules.iot.manage.entity.IotDevice;
import org.jeecg.modules.iot.manage.vo.DeviceFieldModel;
import org.jeecg.modules.iot.manage.vo.DeviceServiceModel;
import org.jeecg.modules.iot.manage.vo.IotDeviceDetail;

/**
 * @Description: DeviceTable
 * @Author: jeecg-boot
 * @Date: 2025-04-24
 * @Version: V1.0
 */
public interface IIotDeviceService extends IService<IotDevice> {





    IotDeviceDetail getDetailById(String id);






    IPage<DeviceFieldModel> queryDeviceFieldsPage(String id, String name, Integer pageNo, Integer pageSize);








    IPage<DeviceServiceModel> queryDeviceServicesPage(String id, String name, Integer pageNo, Integer pageSize);







    String ctrlDevice(CtrlDeviceReq ctrlDeviceReq);






    IPage<DeviceHistoryData> queryHistoryData(String id, String modelCode, Integer pageNo, Integer pageSize);

}
