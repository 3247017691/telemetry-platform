package org.jeecg.modules.iot.manage.demo.ai.service;

import com.alibaba.dashscope.aigc.generation.Generation;
import com.alibaba.dashscope.aigc.generation.GenerationParam;
import com.alibaba.dashscope.aigc.generation.GenerationResult;
import com.alibaba.dashscope.common.Message;
import com.alibaba.dashscope.common.Role;

import java.util.List;
import java.util.Objects;

/**
 * @author muht
 * @create 2025/8/8 11:42
 */
public class AiService {



    // private static final String API_KEY = System.getenv("DASHSCOPE_API_KEY");
    private static final String API_KEY = "REPLACE_AT_RUNTIME";






    public String askAi(String question) {
        Message systemMsg = Message.builder()
                .role(Role.SYSTEM.getValue())
                .content("Youre aprofessionalinventoryforecast.AI, Need topredict thefuturebased onhistoricalsalesdata andcurrentinventory1Monthlyinventorychanges.")
                .build();
        Message userMsg = Message.builder()
                .role(Role.USER.getValue())
                .content(question)
                .build();

        try {
            GenerationParam param = this.buildGenerationParam(List.of(systemMsg, userMsg), false);
            Generation gen = new Generation();
            GenerationResult genRes = gen.call(param);
 
            if (Objects.nonNull(genRes)) {
                return genRes.getOutput()
                        .getChoices()
                        .get(0)
                        .getMessage()
                        .getContent();
            }
        } catch (Exception e) {
            System.out.println("Thebigmodel ofcounseling isabnormal!" + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }


    private GenerationParam buildGenerationParam(List<Message> messages, Boolean streamCall) {
        return GenerationParam.builder()
                .apiKey(API_KEY)
                .model("qwen-max")
                .messages(messages)
                .incrementalOutput(streamCall)
                .resultFormat(GenerationParam.ResultFormat.MESSAGE)
                .temperature(0.2f)
                .enableSearch(false)
                .build();
    }
}
