package org.jeecg.modules.iot.manage.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.jeecg.modules.iot.manage.constant.CommonConst;
import org.jeecg.modules.iot.manage.constant.SeriesDataStartEnum;

import javax.annotation.Nullable;

/**
 * @author muht
 * @date 2025/5/1 22:24
 */
@Data
@AllArgsConstructor
public class InfluxQueryHelper {



    private String bucket ;



    private String start = SeriesDataStartEnum.ONE_DAY.getVal();



    private String stop = "now()";



    private String measurement;



    private String tag;



    private @Nullable String field;




    public InfluxQueryHelper(String bucket,String productCode, String deviceCode, String modelCode) {
        this.bucket = bucket;
        this.measurement = productCode;
        this.tag = deviceCode;
        this.field = modelCode;
    }






    public String getFlux() {
        if (this.tag == null) {
            throw new IllegalArgumentException("InfluxQueryHelper tag is null");
        }

        String flux = """
                from(bucket: "%s")
                    |> range(start: %s, stop: %s)
                    |> filter(fn: (r) => r["_measurement"] == "%s")
                    |> filter(fn: (r) => r["deviceCode"] == "%s")
                """;

        if (field == null) {
            return String.format(flux, bucket, start, stop, measurement, tag);
        } else {
            flux = flux.concat("|> filter(fn: (r) => r[\"_field\"] == \"%s\")");
            return String.format(flux, bucket, start, stop, measurement, tag, field);
        }
    }








    public String getPageFlux(Integer pageNo, Integer pageSize) {
        String flux = getFlux();
        flux.concat("|> limit(n: " + pageSize + ", offset: " + pageSize * (pageNo - 1) + ")");
        return flux;
    }
}
