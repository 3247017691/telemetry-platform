package org.jeecg.modules.iot.manage.service;

import jakarta.servlet.http.HttpServletRequest;
import org.jeecg.modules.iot.manage.dto.dashboard.WorkbenchDashboard;
import org.springframework.web.servlet.ModelAndView;

/**
 * Workstationservices
 *
 * @author muht
 */
public interface IIotWorkbenchService {






    WorkbenchDashboard getDashboard(String warehouseCodes);





    ModelAndView exportXlsProductRatio(HttpServletRequest request);
}
