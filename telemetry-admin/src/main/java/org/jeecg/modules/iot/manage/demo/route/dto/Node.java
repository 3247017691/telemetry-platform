package org.jeecg.modules.iot.manage.demo.route.dto;

import lombok.Data;

import java.util.Objects;

/**
 * PathPlanning Node (one-waychain toparent node))
 *
 * @author muht
 * @date 2025/8/9 16:58
 */
@Data
public class Node {




    private Location location;




    private int x, y;







    private double f = 0.0, g = 0.0, h = 0.0;



    private Node parent;

    public Node(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Node node = (Node) o;
        return x == node.x && y == node.y;
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }




    public String getKey() {
        return x + "," + y;
    }
}
