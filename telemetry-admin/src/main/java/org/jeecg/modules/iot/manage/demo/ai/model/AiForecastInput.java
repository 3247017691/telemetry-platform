package org.jeecg.modules.iot.manage.demo.ai.model;

import lombok.Data;
import org.jeecg.modules.iot.manage.demo.ai.dto.GoodsInfo;

import java.util.List;

/**
 * InputAIAnalysis ofdata
 *
 * @author muht
 * @create 2025/8/12 15:10
 */
@Data
public class AiForecastInput {



    private GoodsInfo GoodsInfo;



    private Integer stockQuantity;



    private List<SaleData> saleDatas;




    @Data
    public static class SaleData {



        private String saleMonth;



        private Integer amount;



        private Boolean isHighSeason;



        private Boolean isPromotionMonth;
    }
}
