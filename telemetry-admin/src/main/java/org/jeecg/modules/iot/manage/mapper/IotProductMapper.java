package org.jeecg.modules.iot.manage.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;
import org.jeecg.modules.iot.manage.dto.dashboard.ProductRatio;
import org.jeecg.modules.iot.manage.entity.IotProduct;

import java.util.List;

/**
 * @Description: List ofequipmentproducts
 * @Author: jeecg-boot
 * @Date: 2025-04-24
 * @Version: V1.0
 */
public interface IotProductMapper extends BaseMapper<IotProduct> {






    List<ProductRatio> selectProductRatio( @Param("warehouseCodeList") List<String> warehouseCodeList);

}
