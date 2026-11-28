package org.jeecg.modules.iot.alert.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.Instant;

/**
 * Timeseriesdatapoints
 *
 * @author muht
 * @create 2025/5/7 15:12
 */
@Data
@AllArgsConstructor
public class SeriesDataPoint {



    private Instant time;



    private Number value;
}
