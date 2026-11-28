package org.jeecg.modules.iot.manage.demo.route;

import org.jeecg.modules.iot.manage.demo.route.dto.Grid;
import org.jeecg.modules.iot.manage.demo.route.dto.Location;
import org.jeecg.modules.iot.manage.demo.route.dto.Node;
import org.jeecg.modules.iot.manage.demo.route.dto.Product;
import org.jeecg.modules.iot.manage.demo.route.service.WarehouseLayoutService;

import java.util.*;

public class MultiProductPickingRouteOptimized3 {




    public static List<Node> calculateOptimalPickingRoute(Node startNode, List<Product> products) {
 
        List<List<Product>> productGroups = groupProductsByAdjacentRows(products);

 
        List<Grid> pickingPoints = new ArrayList<>();
        for (List<Product> productGroup : productGroups) {
 
            Location representativeLocation = productGroup.get(0).getLocation();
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





    private static List<List<Product>> groupProductsByAdjacentRows(List<Product> products) {
 
        Map<String, List<Product>> productsByColumn = new HashMap<>();
        for (Product product : products) {
            Location location = product.getLocation();
 
            String columnKey = location.getZoneName() + "-" + location.getCol();
            productsByColumn.computeIfAbsent(columnKey, k -> new ArrayList<>()).add(product);
        }

 
        List<List<Product>> result = new ArrayList<>();
        for (List<Product> columnProducts : productsByColumn.values()) {
 
            columnProducts.sort(Comparator.comparingInt(p -> p.getLocation().getLine()));

 
            List<Product> currentGroup = new ArrayList<>();
            int lastRow = -1;

            for (Product product : columnProducts) {
                int currentRow = product.getLocation().getLine();

 
                if (currentGroup.isEmpty() || currentRow == lastRow + 1) {
                    currentGroup.add(product);
                } else {
 
                    result.add(new ArrayList<>(currentGroup));
                    currentGroup.clear();
                    currentGroup.add(product);
                }
                lastRow = currentRow;
            }

 
            if (!currentGroup.isEmpty()) {
                result.add(currentGroup);
            }
        }

        return result;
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
                new Product("P004", "Commodities4", new Location("A", 3, 4)),
                new Product("P005", "Commodities5", new Location("A", 4, 4)) // Notadjacent to thefirsttwocommodities.
        );

 
        List<Node> optimalRoute = MultiProductPickingRouteOptimized3.calculateOptimalPickingRoute(startNode, products);

 
        System.out.println("Optimisedpickpath:");
        AStarFinder.printPath(optimalRoute);

 
        System.out.println("\nTheoriginalmethodspickpath:");
        List<Node> originalRoute = MultiProductPickingRoute.calculateOptimalPickingRoute(startNode, products);
        AStarFinder.printPath(originalRoute);

 
        System.out.println("\nResults of thecommoditycluster:");
        List<List<Product>> groups = groupProductsByAdjacentRows(products);
        for (int i = 0; i < groups.size(); i++) {
            System.out.println("Group " + (i+1) + ": ");
            for (Product p : groups.get(i)) {
                Location loc = p.getLocation();
                System.out.println("  " + p.getName() + " (" + loc.getZoneName() +
                        "Sector, Imsorry." + loc.getLine() + "Okay., Imsorry." + loc.getCol() + "Columns)");
            }
        }
    }
}
