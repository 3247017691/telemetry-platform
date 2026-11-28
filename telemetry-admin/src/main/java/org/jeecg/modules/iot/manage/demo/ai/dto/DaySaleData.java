package org.jeecg.modules.iot.manage.demo.ai.dto;

import lombok.Data;
import lombok.experimental.Accessors;

import java.time.LocalDate;

/**
 * Salesdataperday
 *
 * @author muht
 * @create 2025/8/8 11:26
 */
@Data
@Accessors(chain = true)
public class DaySaleData {



    private LocalDate saleDate;



    private Integer saleCount;
}
