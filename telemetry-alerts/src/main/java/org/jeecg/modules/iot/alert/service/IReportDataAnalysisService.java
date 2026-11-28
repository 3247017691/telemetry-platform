package org.jeecg.modules.iot.alert.service;

import org.jeecg.modules.iot.base.mqtt.dto.TransferToAlertMessageDto;

/**
 * Reportingdataanalysisservices
 *
 * @author muht
 * @create 2025/4/28 14:04
 */
public interface IReportDataAnalysisService {






    void reportAnalyse(TransferToAlertMessageDto messageDto);
}
