package org.jeecg.modules.iot.manage.dto.dashboard;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.jeecgframework.poi.excel.annotation.Excel;

/**
 * @author muht
 * @create 2025/5/13 14:59
 */
@Data
@AllArgsConstructor
public class ProductRatio {
    @Schema(description = "Productname")
    @Excel(name="Productname")
    private String productName;
    @Schema(description = "ProductEncoding")
    @Excel(name="ProductEncoding")
    private String productCode;
    @Schema(description = "Number ofequipment (stations))")
    @Excel(name="Number ofequipment (stations))")
    private Integer deviceCount;
    @Schema(description = "Percentage (%)")
    @Excel(name="Percentage (%)")
    private String ratio;
}
