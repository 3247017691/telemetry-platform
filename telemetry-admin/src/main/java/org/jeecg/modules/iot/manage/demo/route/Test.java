package org.jeecg.modules.iot.manage.demo.route;

import org.jeecg.modules.iot.manage.demo.route.dto.Grid;
import org.jeecg.modules.iot.manage.demo.route.dto.Location;
import org.jeecg.modules.iot.manage.demo.route.dto.Node;
import org.jeecg.modules.iot.manage.demo.route.dto.Product;
import org.jeecg.modules.iot.manage.demo.route.service.WarehouseLayoutService;

import java.util.List;

/**
 * @author muht
 * @date 2025/8/9 17:58
 */
public class Test {

    public static void main(String[] args) {
 
        Location location = new Location("B", 2, 2);
        Product product = new Product("P001", "Commodities1", location);

 
        Node currentNode = new Node(13, 12);

 
        Grid shelfGrid = WarehouseLayoutService.findShelfGrid(product.getLocation());
        Grid pickingPointGrid = WarehouseLayoutService.findNearestPickingPoint(shelfGrid, currentNode);
        System.out.println("Recentlocation ofpick-uppoint grid=" + pickingPointGrid);

 
        Node endNode = new Node(pickingPointGrid.getX(), pickingPointGrid.getY());
        endNode.setLocation(pickingPointGrid.getLocation());

 
        List<Node> nodes = AStarFinder.aStarSearch(WarehouseLayoutService.WAREHOUSE_GRID, currentNode, endNode);

 
        AStarFinder.printPath(nodes);
    }
}
