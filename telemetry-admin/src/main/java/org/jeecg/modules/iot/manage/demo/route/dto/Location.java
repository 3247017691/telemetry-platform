package org.jeecg.modules.iot.manage.demo.route.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * Position (CommodityLocationInformationDescription))
 * Thesitemodel can becustomizedaccording to theactualbusinessscene.
 * Like(A, 6, 1.2) ExpressionStorageA-6No. No.-1.2Michael,then you canmap thecargoposition with theactualwarehousegrid.
 * Not toocomplex tomakeabstract here, justdirectly with thegrid x,y Simplematching
 *
 * @author muht
 * @date 2025/8/9 20:28
 */
@Data
@AllArgsConstructor
public class Location {



    private String zoneName;



    private int line;



    private int col;
}
