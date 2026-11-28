package org.jeecg.modules.iot.manage.demo.ai.dto;

import lombok.Data;

import java.math.BigDecimal;

/**
 * Commodityinformation
 *
 * @author muht
 * @create 2025/8/8 11:32
 */
@Data
public class GoodsInfo {



    private String goodsId;



    private String goodsName;



    private String goodsType;



    private BigDecimal goodsPrice;
}
