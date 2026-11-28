package org.jeecg.modules.iot.manage.demo.ai.service;


import org.jeecg.modules.iot.manage.demo.ai.dto.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.Year;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Datasimulationservices
 *
 * @author muht
 * @create 2025/8/8 11:53
 */
public class MockService {
    private static final Random random = new Random();
    private static final Integer year = Year.now().getValue();



    private static final List<MonthDates> dates = getMonthDates();






    public static List<HistorySaleData> getMultiGoodsHistorySaleDatas() {
        List<HistorySaleData> historySaleDatas = new ArrayList<>();
        List<GoodsInfo> goodsInfoList = getGoodsInfoList();
        for (GoodsInfo goodsInfo : goodsInfoList) {
            historySaleDatas.add(getHistorySaleDatas(goodsInfo));
        }
        return historySaleDatas;
    }






    public static HistorySaleData getHistorySaleDatas(GoodsInfo goodsInfo) {
        List<MonthSaleData> monthSaleDatas = new ArrayList<>();

 
        dates.stream()
                .forEach(monthDates -> {
                    Integer month = monthDates.getMonth();
 
                    List<LocalDate> dateList = monthDates.getDates();
 
                    List<DaySaleData> daySaleDatas = dateList.stream()
                            .map(date -> new DaySaleData()
                                    .setSaleDate(date)
                                    .setSaleCount(getRandomSaleCount()))
                            .toList();

 
                    MonthSaleData monthSaleData = new MonthSaleData();
                    monthSaleData.setSaleMonth(year + "-" + month + "Month");
 
                    int amount = daySaleDatas.stream()
                            .map(data -> data.getSaleCount())
                            .mapToInt(Integer::intValue)
                            .sum();
                    monthSaleData.setAmount(amount);
 
                    monthSaleData.setIsHighSeason(false);
 
                    monthSaleData.setIsPromotion(false);
                    monthSaleData.setDaySaleDatas(daySaleDatas);
                    monthSaleDatas.add(monthSaleData);
                });

 
        HistorySaleData historySaleData = new HistorySaleData();
        historySaleData.setGoodsInfo(goodsInfo);
        historySaleData.setMonthSaleDatas(monthSaleDatas);
        historySaleData.setStockQuantity(5000);
        return historySaleData;
    }






    public static List<MonthDates> getMonthDates() {
        List<MonthDates> monthDatesList = new ArrayList<>();
        LocalDate today = LocalDate.now();

        YearMonth startMonth = YearMonth.from(today).minusMonths(3);
        YearMonth endMonth = YearMonth.from(today).minusMonths(1);

 
        for (YearMonth month = startMonth; !month.isAfter(endMonth); month = month.plusMonths(1)) {
            int daysInMonth = month.lengthOfMonth();
            MonthDates monthDates = new MonthDates();
            monthDates.setMonth(month.getMonth().getValue());
            for (int day = 1; day <= daysInMonth; day++) {
                monthDates.getDates().add(month.atDay(day));
            }
            monthDatesList.add(monthDates);
        }
        return monthDatesList;
    }






    public static Integer getRandomSaleCount() {
        Integer min = 1;
        Integer max = 50;
        return random.nextInt(max - min + 1) + min;
    }






    private static List<GoodsInfo> getGoodsInfoList() {
        List<GoodsInfo> goodsInfoList = new ArrayList<>();
        GoodsInfo fridge = new GoodsInfo();
        fridge.setGoodsId("GOODS-1");
        fridge.setGoodsName("Refrigerator");
        fridge.setGoodsType("Homeelectricity");
        fridge.setGoodsPrice(new BigDecimal("199.0"));

        GoodsInfo washer = new GoodsInfo();
        washer.setGoodsId("GOODS-2");
        washer.setGoodsName("Laundrymachine");
        washer.setGoodsType("Homeelectricity");
        washer.setGoodsPrice(new BigDecimal("340.0"));

        GoodsInfo dryer = new GoodsInfo();
        dryer.setGoodsId("GOODS-3");
        dryer.setGoodsName("Electricblow.");
        dryer.setGoodsType("Dailysupplies");
        dryer.setGoodsPrice(new BigDecimal("98.0"));

        GoodsInfo kettle = new GoodsInfo();
        kettle.setGoodsId("GOODS-4");
        kettle.setGoodsName("Powerpot.");
        kettle.setGoodsType("Dailysupplies");
        kettle.setGoodsPrice(new BigDecimal("34.0"));

        GoodsInfo keyboard = new GoodsInfo();
        keyboard.setGoodsId("GOODS-4");
        keyboard.setGoodsName("Keyboard");
        keyboard.setGoodsType("Officesupplies");
        keyboard.setGoodsPrice(new BigDecimal("119.0"));

        return List.of(fridge, washer, dryer, kettle, keyboard);
    }
}
