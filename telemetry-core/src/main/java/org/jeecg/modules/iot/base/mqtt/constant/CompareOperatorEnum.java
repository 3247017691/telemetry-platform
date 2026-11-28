package org.jeecg.modules.iot.base.mqtt.constant;

import lombok.AllArgsConstructor;
import lombok.Getter;




@Getter
@AllArgsConstructor
public enum CompareOperatorEnum {
    GT("gt", ">", (a, b) -> a > b),
    LT("lt", "<", (a, b) -> a < b),
    EGT("egt", ">=", (a, b) -> a >= b),
    ELT("elt", "<=", (a, b) -> a <= b),
    EQ("eq", "==", (a, b) -> a == b),
    NEQ("neq", "!=", (a, b) -> a != b),
    ;

    private String val;
    private String desc;
    private CompareFunction compareFunc;







    public static CompareOperatorEnum getOperatorEnum(String val) {
        for (CompareOperatorEnum e : values()) {
            if (e.getVal().equals(val)) {
                return e;
            }
        }
        return null;
    }




    @FunctionalInterface
    public interface CompareFunction {






        boolean compare(Double a, Double b);
    }
}

