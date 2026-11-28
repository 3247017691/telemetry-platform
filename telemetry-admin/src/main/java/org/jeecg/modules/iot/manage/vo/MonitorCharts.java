package org.jeecg.modules.iot.manage.vo;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

/**
 * Monitoriconclass fororganizationalwatchlists toreturndata,organisemultiplecharts withdevices
 *
 * @author muht
 * @date 2025/5/2 07:34
 */
@Data
public class MonitorCharts {



    private final List<MonitorChart> charts = new ArrayList<>();
}
