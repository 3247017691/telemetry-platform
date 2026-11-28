package org.jeecg.modules.iot.manage.demo.ai.model;

import com.alibaba.fastjson.JSON;
import lombok.Data;
import org.jeecg.modules.iot.manage.demo.ai.dto.GoodsInfo;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author muht
 * @create 2025/8/12 15:15
 */
@Data
public class AiForecastOutput {



    private GoodsInfo GoodsInfo;



    private List<ForecastSaleData> forecastSaleDatas;



    private String startDate;



    private String endDate;

    public static void main(String[] args) {
        GoodsInfo goodsInfo = new GoodsInfo();
        goodsInfo.setGoodsName("Tradenames");
        goodsInfo.setGoodsId("Commoditiesid");
        goodsInfo.setGoodsType("Type ofcommodity");
        goodsInfo.setGoodsPrice(new BigDecimal("19.9"));

        AiForecastOutput output = new AiForecastOutput();
        output.setGoodsInfo(goodsInfo);
        output.setStartDate("2025-08-01");
        output.setEndDate("2025-10-31");

        ForecastSaleData next = new ForecastSaleData();
        next.setSaleCount(300);
        next.setSaleMonth("2025-8Month");
        next.setGrowthRatio(-0.1);
        next.setRemark("Based onpastefficiencychangeanalysis,specialdescription ofprojectedsales for themonth");

        ForecastSaleData next2 = new ForecastSaleData();
        next2.setSaleCount(400);
        next2.setSaleMonth("2025-9Month");
        next2.setGrowthRatio(0.33);
        next2.setRemark("Based onpastefficiencychangeanalysis,specialdescription ofprojectedsales for themonth");

        ForecastSaleData next3 = new ForecastSaleData();
        next3.setSaleCount(500);
        next3.setSaleMonth("2025-9Month");
        next3.setGrowthRatio(0.25);
        next3.setRemark("Based onpastefficiencychangeanalysis,specialdescription ofprojectedsales for themonth");
 
        output.setForecastSaleDatas(List.of(next, next2, next3));

        System.out.println(JSON.toJSONString(output));
    }




    @Data
    public static class ForecastSaleData {



        private String saleMonth;



        private Integer saleCount;



        private Double growthRatio;



        private String remark;
    }
}
