package org.jeecg.modules.iot.manage.demo.ai.dto;

import lombok.Data;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Date of themonth
 *
 * @author muht
 * @create 2025/8/8 15:44
 */
@Data
public class MonthDates {



    private Integer month;



    private final List<LocalDate> dates = new ArrayList<>();
}
