package org.jeecg.modules.iot.manage.demo.ai.dto;

import lombok.Data;

import java.util.List;

/**
 * Monthlysalesdata
 *
 * @author muht
 * @create 2025/8/8 15:50
 */
@Data
public class MonthSaleData {



    private String saleMonth;



    private Boolean isHighSeason;



    private Boolean isPromotion;



    private Integer amount;



    private List<DaySaleData> daySaleDatas;
}
