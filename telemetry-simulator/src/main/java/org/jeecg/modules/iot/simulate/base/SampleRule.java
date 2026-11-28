package org.jeecg.modules.iot.simulate.base;

import com.alibaba.fastjson2.JSONObject;

import java.util.List;




@FunctionalInterface
public interface SampleRule {







    Object getSample(List<JSONObject> samples, int round);
}
