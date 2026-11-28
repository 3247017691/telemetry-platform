package org.jeecg.modules.iot.simulate.base;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.util.CollectionUtils;

import java.util.Random;




@Getter
@AllArgsConstructor
public enum SamplesRuleEnum {
    RANDOM("random", getRandomRule(), "RandomPolicy"),
    BACK_AND_FORTH("back_and_forth", getBackAndForthRule(), "RewindPolicy"),
    LOOP("loop", getLoopRule(), "CyclePolicy");

    private String name;
    private SampleRule rule;
    private String desc;






    public static SampleRule getRandomRule() {
        return (samples, round) -> {
            if (CollectionUtils.isEmpty(samples)) {
                throw new RuntimeException("Thesample isempty!");
            }
            Random random = new Random();
            int index = random.nextInt(samples.size());
            return samples.get(index);
        };
    }






    public static SampleRule getBackAndForthRule() {
        return (samples, round) -> {
            if (CollectionUtils.isEmpty(samples)) {
                throw new RuntimeException("Thesample isempty!");
            }
            int idx = round % samples.size();
            boolean forth = (round / samples.size()) % 2 == 0;
            if (!forth) {
                idx = samples.size() - 1 - idx;
            }
            return samples.get(idx);
        };
    }






    public static SampleRule getLoopRule() {
        return (samples, round) -> {
            if (CollectionUtils.isEmpty(samples)) {
                throw new RuntimeException("Thesample isempty!");
            }
            int idx = round % samples.size();
            return samples.get(idx);
        };
    }







    public static SamplesRuleEnum getSamplesRule(String name) {
        for (SamplesRuleEnum rule : SamplesRuleEnum.values()) {
            if (rule.getName().equals(name)) {
                return rule;
            }
        }
        return null;
    }
}
