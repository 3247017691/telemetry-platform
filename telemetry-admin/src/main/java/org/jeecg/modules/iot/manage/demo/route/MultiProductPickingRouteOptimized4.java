package org.jeecg.modules.iot.manage.demo.route;

import org.jeecg.modules.iot.manage.demo.route.dto.Grid;
import org.jeecg.modules.iot.manage.demo.route.dto.Location;
import org.jeecg.modules.iot.manage.demo.route.dto.Node;
import org.jeecg.modules.iot.manage.demo.route.dto.Product;
import org.jeecg.modules.iot.manage.demo.route.service.WarehouseLayoutService;

import java.util.*;

public class MultiProductPickingRouteOptimized4 {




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




    public static RouteWithProducts calculateOptimalPickingRouteWithProducts(Node startNode, List<Product> products) {
 
        List<List<Product>> productGroups = groupProductsByAdjacentRows(products);

 
        List<PickingPointWithProducts> pickingPointsWithProducts = new ArrayList<>();
        for (List<Product> productGroup : productGroups) {
 
            Location representativeLocation = productGroup.get(0).getLocation();
            Grid shelfGrid = WarehouseLayoutService.findShelfGrid(representativeLocation);
            Grid pickingPointGrid = WarehouseLayoutService.findNearestPickingPoint(shelfGrid, startNode);
            pickingPointsWithProducts.add(new PickingPointWithProducts(pickingPointGrid, productGroup));
        }

 
        List<PickingPointWithProducts> optimizedOrder = optimizePickingOrderWithProducts(startNode, pickingPointsWithProducts);

 
        List<Node> fullPath = new ArrayList<>();
        List<List<Product>> productsAtEachPoint = new ArrayList<>();
        Node current = startNode;

        for (PickingPointWithProducts pickingPointWithProducts : optimizedOrder) {
            Grid pickingPoint = pickingPointWithProducts.getPickingPoint();
            Node target = new Node(pickingPoint.getX(), pickingPoint.getY());
            target.setLocation(pickingPoint.getLocation());
            List<Node> segment = AStarFinder.aStarSearch(WarehouseLayoutService.WAREHOUSE_GRID, current, target);

 
            if (segment.size() > 1) {
                fullPath.addAll(segment.subList(1, segment.size()));
            } else {
                fullPath.addAll(segment);
            }

 
            productsAtEachPoint.add(pickingPointWithProducts.getProducts());

            current = target;
        }

        return new RouteWithProducts(fullPath, productsAtEachPoint);
    }




    private static List<PickingPointWithProducts> optimizePickingOrderWithProducts(Node startNode,
        List<PickingPointWithProducts> pickingPointsWithProducts) {
        List<PickingPointWithProducts> optimized = new ArrayList<>();
        List<PickingPointWithProducts> remaining = new ArrayList<>(pickingPointsWithProducts);
        Node current = startNode;

        while (!remaining.isEmpty()) {
 
            PickingPointWithProducts nearest = findNearestPointWithProducts(current, remaining);
            optimized.add(nearest);
            remaining.remove(nearest);
            current = new Node(nearest.getPickingPoint().getX(), nearest.getPickingPoint().getY());
        }

        return optimized;
    }




    private static PickingPointWithProducts findNearestPointWithProducts(Node current,
        List<PickingPointWithProducts> points) {
        PickingPointWithProducts nearest = points.get(0);
        double minDistance = calculateDistance(current,
            new Node(nearest.getPickingPoint().getX(), nearest.getPickingPoint().getY()));

        for (int i = 1; i < points.size(); i++) {
            PickingPointWithProducts point = points.get(i);
            double distance = calculateDistance(current,
                new Node(point.getPickingPoint().getX(), point.getPickingPoint().getY()));
            if (distance < minDistance) {
                minDistance = distance;
                nearest = point;
            }
        }

        return nearest;
    }

    public static void main(String[] args) {
 
        Node startNode = new Node(13, 12);

 
        List<Product> products = Arrays.asList(
                new Product("P003", "Commodities3", new Location("A", 1, 4)),
                new Product("P004", "Commodities4", new Location("A", 3, 4)),
                new Product("P004", "Commodities4", new Location("A", 3, 5)),
                new Product("P005", "Commodities5", new Location("A", 4, 5)) // Notadjacent to thefirsttwocommodities.
        );

 
        RouteWithProducts routeWithProducts = calculateOptimalPickingRouteWithProducts(startNode, products);

 
        System.out.println("Optimizedpickpath (withcommodityinformation)):");
        printPathWithProducts(routeWithProducts);

 
        System.out.println("\nTheoriginalmethodspickpath:");
        List<Node> originalRoute = MultiProductPickingRoute.calculateOptimalPickingRoute(startNode, products);
        AStarFinder.printPath(originalRoute);
    }




    public static void printPathWithProducts(RouteWithProducts routeWithProducts) {
        List<Node> path = routeWithProducts.getPath();
        List<List<Product>> productsAtEachPoint = routeWithProducts.getProductsAtEachPoint();

        int productPointIndex = 0;
        List<Product> currentProducts = productsAtEachPoint.isEmpty() ?
            new ArrayList<>() : productsAtEachPoint.get(0);

        for (int i = 0; i < path.size(); i++) {
            Node node = path.get(i);
            System.out.print("(" + node.getX() + "," + node.getY() + ")");

 
            boolean isPickingPoint = false;
            for (Product product : currentProducts) {
                Location location = product.getLocation();
                Grid shelfGrid = WarehouseLayoutService.findShelfGrid(location);
                Grid expectedPickingPoint = WarehouseLayoutService.findNearestPickingPoint(shelfGrid, node);
                if (expectedPickingPoint.getX() == node.getX() && expectedPickingPoint.getY() == node.getY()) {
                    isPickingPoint = true;
                    break;
                }
            }

            if (isPickingPoint && !currentProducts.isEmpty()) {
                System.out.print(" Location(");
                for (int j = 0; j < currentProducts.size(); j++) {
                    if (j > 0) System.out.print(",");
                    Product product = currentProducts.get(j);
                    Location loc = product.getLocation();
                    System.out.print("zoneName=" + loc.getZoneName() + ", line=" + loc.getLine() +
                        ", col=" + loc.getCol());
                }
                System.out.print(")");

                productPointIndex++;
                if (productPointIndex < productsAtEachPoint.size()) {
                    currentProducts = productsAtEachPoint.get(productPointIndex);
                } else {
                    currentProducts = new ArrayList<>();
                }
            }

            if (i < path.size() - 1) {
                System.out.print(" -> ");
            }
        }
        System.out.println();
    }




    public static class PickingPointWithProducts {
        private Grid pickingPoint;
        private List<Product> products;

        public PickingPointWithProducts(Grid pickingPoint, List<Product> products) {
            this.pickingPoint = pickingPoint;
            this.products = products;
        }

        public Grid getPickingPoint() {
            return pickingPoint;
        }

        public List<Product> getProducts() {
            return products;
        }
    }




    public static class RouteWithProducts {
        private List<Node> path;
        private List<List<Product>> productsAtEachPoint;

        public RouteWithProducts(List<Node> path, List<List<Product>> productsAtEachPoint) {
            this.path = path;
            this.productsAtEachPoint = productsAtEachPoint;
        }

        public List<Node> getPath() {
            return path;
        }

        public List<List<Product>> getProductsAtEachPoint() {
            return productsAtEachPoint;
        }
    }
}
