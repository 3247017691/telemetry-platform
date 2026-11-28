package org.jeecg.modules.iot.manage.demo.route;

import org.jeecg.modules.iot.manage.demo.route.dto.Grid;
import org.jeecg.modules.iot.manage.demo.route.dto.Location;
import org.jeecg.modules.iot.manage.demo.route.dto.Node;
import org.jeecg.modules.iot.manage.demo.route.dto.Product;
import org.jeecg.modules.iot.manage.demo.route.service.WarehouseLayoutService;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MultiProductPickingRouteOptimized2 {




    public static List<Node> calculateOptimalPickingRoute(Node startNode, List<Product> products) {
 
        Map<String, List<Product>> productsByShelfRow = groupProductsByShelfRow(products);

 
        List<Grid> pickingPoints = new ArrayList<>();
        for (List<Product> productList : productsByShelfRow.values()) {
 
            Location representativeLocation = productList.get(0).getLocation();
            Grid shelfGrid = WarehouseLayoutService.findShelfGrid(representativeLocation);
            Grid pickingPointGrid = WarehouseLayoutService.findNearestPickingPoint(shelfGrid, startNode);
            pickingPoints.add(pickingPointGrid);
        }

 
        List<Grid> optimizedOrder = optimizePickingOrder(startNode, pickingPoints);

 
        List<Node> fullPath = new ArrayList<>();
        Node current = startNode;

        for (Grid pickingPoint : optimizedOrder) {
            Node target = new Node(pickingPoint.getX(), pickingPoint.getY());
            target.setLocation(pickingPoint.getLocation());
            List<Node> segment = AStarFinder.aStarSearch(WarehouseLayoutService.WAREHOUSE_GRID, current, target);

 
            if (segment.size() > 1) {
                fullPath.addAll(segment.subList(1, segment.size()));
            } else {
                fullPath.addAll(segment);
            }

            current = target;
        }

        return fullPath;
    }





    private static Map<String, List<Product>> groupProductsByShelfRow(List<Product> products) {
        Map<String, List<Product>> groupedProducts = new HashMap<>();

        for (Product product : products) {
            Location location = product.getLocation();
 
            String shelfRowKey = location.getZoneName() + "-" + location.getCol();
            groupedProducts.computeIfAbsent(shelfRowKey, k -> new ArrayList<>()).add(product);
        }

        return groupedProducts;
    }




    private static List<Grid> optimizePickingOrder(Node startNode, List<Grid> pickingPoints) {
        List<Grid> optimized = new ArrayList<>();
        List<Grid> remaining = new ArrayList<>(pickingPoints);
        Node current = startNode;

        while (!remaining.isEmpty()) {
 
            Grid nearest = findNearestPoint(current, remaining);
            optimized.add(nearest);
            remaining.remove(nearest);
            current = new Node(nearest.getX(), nearest.getY());
        }

        return optimized;
    }




    private static Grid findNearestPoint(Node current, List<Grid> points) {
        Grid nearest = points.get(0);
        double minDistance = calculateDistance(current, new Node(nearest.getX(), nearest.getY()));

        for (int i = 1; i < points.size(); i++) {
            Grid point = points.get(i);
            double distance = calculateDistance(current, new Node(point.getX(), point.getY()));
            if (distance < minDistance) {
                minDistance = distance;
                nearest = point;
            }
        }

        return nearest;
    }




    private static double calculateDistance(Node a, Node b) {
        return Math.sqrt(Math.pow(a.getX() - b.getX(), 2) + Math.pow(a.getY() - b.getY(), 2));
    }

    public static void main(String[] args) {
 
        Node startNode = new Node(13, 12);

 
        List<Product> products = Arrays.asList(
 
 
            new Product("P003", "Commodities3", new Location("A", 1, 4)),
            new Product("P004", "Commodities4", new Location("A", 3, 4))
        );

 
        List<Node> optimalRoute = MultiProductPickingRouteOptimized2.calculateOptimalPickingRoute(startNode, products);

 
        System.out.println("Optimisedpickpath:");
        AStarFinder.printPath(optimalRoute);

 
        System.out.println("\nTheoriginalmethodspickpath:");
        List<Node> originalRoute = MultiProductPickingRoute.calculateOptimalPickingRoute(startNode, products);
        AStarFinder.printPath(originalRoute);
    }
}
