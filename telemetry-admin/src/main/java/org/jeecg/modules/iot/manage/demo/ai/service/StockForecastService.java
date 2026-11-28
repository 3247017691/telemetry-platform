package org.jeecg.modules.iot.manage.demo.ai.service;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONArray;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.text.StringSubstitutor;
import org.jeecg.modules.iot.manage.demo.ai.dto.HistorySaleData;
import org.jeecg.modules.iot.manage.demo.ai.model.AiForecastInput;
import org.jeecg.modules.iot.manage.demo.ai.model.AiForecastOutput;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.Map;

/**
 * Smartinventoryforecastingservices
 *
 * @author muht
 * @create 2025/8/8 11:21
 */
@Slf4j
public class StockForecastService {
    private static final StockForecastService stockForecastService = new StockForecastService();




    private static final String PROMPT_TEMPLATE_PATH = "D:\\idea_workspace\\cbec-wms\\telemetry-platform\\telemetry-admin\\src\\main\\java\\org\\jeecg\\modules\\iot\\manage\\demo\\ai\\service\\StockForecastPrompt.md";
    // private static final String PROMPT_TEMPLATE_PATH = "/Users/muhaotian/IdeaProjects/cbec-wms/telemetry-platform/telemetry-admin/src/main/java/org/jeecg/modules/iot/manage/ai/service/StockForecastPrompt.md";




    private final AiService aiService = new AiService();

    public static void main(String[] args) {
        stockForecastService.stockForecast();
    }




    public void stockForecast() {
 
        List<HistorySaleData> historySaleDataList = MockService.getMultiGoodsHistorySaleDatas();
 
        List<AiForecastInput> inputDatas = historySaleDataList.stream()
                .map(data -> {
                    AiForecastInput aiForecastInput = new AiForecastInput();
                    aiForecastInput.setGoodsInfo(data.getGoodsInfo());
                    List<AiForecastInput.SaleData> saleDataList = data.getMonthSaleDatas().stream()
                            .map(monthSaleData -> {
                                AiForecastInput.SaleData saleData = new AiForecastInput.SaleData();
 
                                saleData.setSaleMonth(monthSaleData.getSaleMonth());
 
                                saleData.setAmount(monthSaleData.getAmount());
 
                                saleData.setIsHighSeason(monthSaleData.getIsHighSeason());
 
                                saleData.setIsPromotionMonth(monthSaleData.getIsPromotion());
                                return saleData;
                            }).toList();
 
                    aiForecastInput.setSaleDatas(saleDataList);
                    aiForecastInput.setStockQuantity(data.getStockQuantity());
                    return aiForecastInput;
                })
                .toList();

        log.info("Enter thedata for thesale of thelargemodel{}", JSON.toJSONString(inputDatas));

 
        String promptTemplate = stockForecastService.getPromptTemplate();

 
        Map<String, String> data = Map.of("historySaleDatas", JSON.toJSONString(inputDatas));
        StringSubstitutor engine = new StringSubstitutor(data);
        engine.setEnableSubstitutionInVariables(true);
 
        String fullPrompt = engine.replace(promptTemplate);

 
        String result = aiService.askAi(fullPrompt);

 
        List<AiForecastOutput> aiForecastOutputs = JSONArray.parseArray(result, AiForecastOutput.class);
        log.info("Largemodelresultsresolution={}", JSON.toJSONString(aiForecastOutputs));
    }






    private String getPromptTemplate() {
        try {
            String prompt = Files.readString(Paths.get(PROMPT_TEMPLATE_PATH));
            return prompt;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

}
