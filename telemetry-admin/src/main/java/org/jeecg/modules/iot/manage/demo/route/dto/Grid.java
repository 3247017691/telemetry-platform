package org.jeecg.modules.iot.manage.demo.route.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * GridCoordinates
 *
 * @author muht
 * @create 2025/8/11 12:00
 */
@Data
@AllArgsConstructor
public class Grid {



    private Location location;




    private int x;



    private int y;



    private int type;

    public Grid(int x, int y, int type) {
        this.x = x;
        this.y = y;
        this.type = type;
    }



    public static Grid of(int x, int y) {
        return new Grid(x, y, GridType.SHELF);
    }

    public static Grid of(int x, int y, int type) {
        return new Grid(x, y, type);
    }
}
