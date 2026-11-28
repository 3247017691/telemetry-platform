package org.jeecg.modules.iot.manage.demo.ai.dto;

import lombok.Data;

import java.util.List;

/**
 * Historicalsalesdata
 *
 * @author muht
 * @create 2025/8/8 11:24
 */
@Data
public class HistorySaleData {



    private GoodsInfo GoodsInfo;



    private List<MonthSaleData> monthSaleDatas;



    private int stockQuantity;

}
