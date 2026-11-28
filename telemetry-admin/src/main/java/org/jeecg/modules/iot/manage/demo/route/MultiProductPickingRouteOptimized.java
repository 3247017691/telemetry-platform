package org.jeecg.modules.iot.manage.demo.route;

import org.jeecg.modules.iot.manage.demo.route.dto.Grid;
import org.jeecg.modules.iot.manage.demo.route.dto.Location;
import org.jeecg.modules.iot.manage.demo.route.dto.Node;
import org.jeecg.modules.iot.manage.demo.route.dto.Product;
import org.jeecg.modules.iot.manage.demo.route.service.WarehouseLayoutService;

import java.util.*;

public class MultiProductPickingRouteOptimized {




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




    private static double calculateDistance(Node a, Node b) {
        return Math.sqrt(Math.pow(a.getX() - b.getX(), 2) + Math.pow(a.getY() - b.getY(), 2));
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

    public static void main(String[] args) {
 
        Node startNode = new Node(13, 12);

 
        List<Product> products = Arrays.asList(
                new Product("P003", "Commodities3", new Location("A", 1, 4)),
                new Product("P004", "Commodities4", new Location("A", 3, 4)),
                new Product("P005", "Commodities5", new Location("A", 3, 5)),
                new Product("P006", "Commodities6", new Location("C", 4, 5)) // Notadjacent to thefirsttwocommodities.
        );

 
        RouteWithProducts routeWithProducts = calculateOptimalPickingRouteWithProducts(startNode, products);

 
        System.out.println("Optimizedpickpath (withcommodityinformation)):");
        printPathWithProducts(routeWithProducts);

 
        System.out.println("\nSVGGraphicalData:");
        String svgData = generateSVGData(routeWithProducts, startNode, products);
        System.out.println(svgData);

 
        saveSVGToFile(svgData, "picking_route.svg");

 
        System.out.println("\nCoordinatePointData:");
        List<PointWithInfo> pointsData = generatePointsData(routeWithProducts, startNode, products);
        for (PointWithInfo point : pointsData) {
            System.out.println(point);
        }

 
        System.out.println("\nVisualization ofTextFormats:");
        String textVisualization = generateTextVisualization(routeWithProducts, startNode, products);
        System.out.println(textVisualization);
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




    public static String generateSVGData(RouteWithProducts routeWithProducts, Node startNode, List<Product> products) {
        StringBuilder svg = new StringBuilder();
        int width = 1040; 
        int height = 600; 
        int cellWidth = 40;
        int cellHeight = 40;

        svg.append("<svg width=\"").append(width).append("\" height=\"").append(height).append("\" xmlns=\"http://www.w3.org/2000/svg\">\n");

 
        for (int row = 0; row < 15; row++) {
            for (int col = 0; col < 26; col++) {
                int x = col * cellWidth;
                int y = row * cellHeight;

 
                String fillColor = "#ffffff"; 
                switch (WarehouseLayoutService.WAREHOUSE_GRID[row][col]) {
                    case 0:  // STATN Start/EndpointArea
                        fillColor = "#cccccc";
                        break;
                    case 1:  // AISLE Channels
                        fillColor = "#f0f0f0";
                        break;
                    case 2:  // SHELF Garment
                        fillColor = "#87CEEB";
                        break;
                    case 3:  // POINT Pickingpoints
                        fillColor = "#FFD700";
                        break;
                }

                svg.append(String.format("  <rect x=\"%d\" y=\"%d\" width=\"%d\" height=\"%d\" fill=\"%s\" stroke=\"#ccc\" stroke-width=\"1\" />\n",
                        x, y, cellWidth, cellHeight, fillColor));
            }
        }

 
        for (int row = 0; row <= 15; row++) {
            svg.append(String.format("  <line x1=\"0\" y1=\"%d\" x2=\"%d\" y2=\"%d\" stroke=\"#999\" stroke-width=\"1\" />\n",
                    row * cellHeight, 26 * cellWidth, row * cellHeight));
        }
        for (int col = 0; col <= 26; col++) {
            svg.append(String.format("  <line x1=\"%d\" y1=\"0\" x2=\"%d\" y2=\"%d\" stroke=\"#999\" stroke-width=\"1\" />\n",
                    col * cellWidth, col * cellWidth, 15 * cellHeight));
        }

 
        List<Node> path = routeWithProducts.getPath();
        if (!path.isEmpty()) {
            svg.append("   \n");
            svg.append("  <polyline points=\"");
 
            svg.append(String.format("%d,%d ", startNode.getY() * cellWidth + cellWidth / 2, startNode.getX() * cellHeight + cellHeight / 2));
 
            for (Node node : path) {
                svg.append(String.format("%d,%d ", node.getY() * cellWidth + cellWidth / 2, node.getX() * cellHeight + cellHeight / 2));
            }
            svg.append("\" fill=\"none\" stroke=\"blue\" stroke-width=\"3\" />\n");
        }

 
        svg.append(String.format("  <circle cx=\"%d\" cy=\"%d\" r=\"8\" fill=\"green\" />\n",
                startNode.getY() * cellWidth + cellWidth / 2, startNode.getX() * cellHeight + cellHeight / 2));
        svg.append(String.format("  <text x=\"%d\" y=\"%d\" fill=\"black\" font-size=\"12\" font-weight=\"bold\">Start</text>\n",
                startNode.getY() * cellWidth + cellWidth / 2 + 10, startNode.getX() * cellHeight + cellHeight / 2 - 10));

 
        List<List<Product>> productsAtEachPoint = routeWithProducts.getProductsAtEachPoint();

 
        Set<String> drawnPoints = new HashSet<>();

        for (int i = 0; i < productsAtEachPoint.size(); i++) {
            List<Product> productGroup = productsAtEachPoint.get(i);
            if (!productGroup.isEmpty()) {
                Product firstProduct = productGroup.get(0);
                Location location = firstProduct.getLocation();
                Grid shelfGrid = WarehouseLayoutService.findShelfGrid(location);
                Grid pickingPoint = WarehouseLayoutService.findNearestPickingPoint(shelfGrid, startNode);

 
                String pointKey = pickingPoint.getX() + "," + pickingPoint.getY();

 
                if (!drawnPoints.contains(pointKey)) {
 
                    svg.append(String.format("  <circle cx=\"%d\" cy=\"%d\" r=\"8\" fill=\"red\" />\n",
                            pickingPoint.getY() * cellWidth + cellWidth / 2, pickingPoint.getX() * cellHeight + cellHeight / 2));

 
                    StringBuilder productInfo = new StringBuilder();
 
                    for (List<Product> group : productsAtEachPoint) {
                        if (!group.isEmpty()) {
                            Product firstP = group.get(0);
                            Location loc = firstP.getLocation();
                            Grid shelf = WarehouseLayoutService.findShelfGrid(loc);
                            Grid point = WarehouseLayoutService.findNearestPickingPoint(shelf, startNode);

 
                            if (point.getX() == pickingPoint.getX() && point.getY() == pickingPoint.getY()) {
                                for (int j = 0; j < group.size(); j++) {
                                    if (productInfo.length() > 0) productInfo.append(", ");
                                    Product p = group.get(j);
                                    productInfo.append(p.getName()).append("(Okay.").append(p.getLocation().getLine())
                                            .append(",Columns").append(p.getLocation().getCol()).append(")");
                                }
                            }
                        }
                    }

                    svg.append(String.format("  <text x=\"%d\" y=\"%d\" fill=\"black\" font-size=\"10\">%s</text>\n",
                            pickingPoint.getY() * cellWidth + cellWidth / 2 + 10, pickingPoint.getX() * cellHeight + cellHeight / 2 - 10, productInfo.toString()));

                    drawnPoints.add(pointKey);
                }
            }
        }

 
        svg.append("   \n");
        svg.append("  <rect x=\"850\" y=\"20\" width=\"15\" height=\"15\" fill=\"#cccccc\" stroke=\"#999\" />\n");
        svg.append("  <text x=\"870\" y=\"32\" font-size=\"12\">Start/EndpointArea</text>\n");

        svg.append("  <rect x=\"850\" y=\"40\" width=\"15\" height=\"15\" fill=\"#f0f0f0\" stroke=\"#999\" />\n");
        svg.append("  <text x=\"870\" y=\"52\" font-size=\"12\">Channels</text>\n");

        svg.append("  <rect x=\"850\" y=\"60\" width=\"15\" height=\"15\" fill=\"#87CEEB\" stroke=\"#999\" />\n");
        svg.append("  <text x=\"870\" y=\"72\" font-size=\"12\">Garment</text>\n");

        svg.append("  <rect x=\"850\" y=\"80\" width=\"15\" height=\"15\" fill=\"#FFD700\" stroke=\"#999\" />\n");
        svg.append("  <text x=\"870\" y=\"92\" font-size=\"12\">Pickingpoints</text>\n");

        svg.append("  <circle cx=\"857\" y=\"110\" r=\"6\" fill=\"green\" />\n");
        svg.append("  <text x=\"870\" y=\"114\" font-size=\"12\">Start</text>\n");

        svg.append("  <circle cx=\"857\" y=\"130\" r=\"6\" fill=\"red\" />\n");
        svg.append("  <text x=\"870\" y=\"134\" font-size=\"12\">Pickingpoints</text>\n");

        svg.append("  <line x1=\"850\" y1=\"150\" x2=\"870\" y2=\"150\" stroke=\"blue\" stroke-width=\"3\" />\n");
        svg.append("  <text x=\"875\" y=\"154\" font-size=\"12\">SelectionPath</text>\n");

        svg.append("</svg>");
        return svg.toString();
    }




    public static void saveSVGToFile(String svgData, String filename) {
        try {
            java.nio.file.Files.write(
                    java.nio.file.Paths.get(filename),
                    svgData.getBytes(java.nio.charset.StandardCharsets.UTF_8)
            );
            System.out.println("SVGFilesaved to: " + filename);
        } catch (java.io.IOException e) {
            System.err.println("SaveSVGErrorwhileFile: " + e.getMessage());
        }
    }




    public static List<PointWithInfo> generatePointsData(RouteWithProducts routeWithProducts, Node startNode, List<Product> products) {
        List<PointWithInfo> points = new ArrayList<>();

 
        points.add(new PointWithInfo(startNode.getX(), startNode.getY(), PointType.START, null));

 
        List<Node> path = routeWithProducts.getPath();
        List<List<Product>> productsAtEachPoint = routeWithProducts.getProductsAtEachPoint();

        int productPointIndex = 0;
        List<Product> currentProducts = productsAtEachPoint.isEmpty() ?
                new ArrayList<>() : productsAtEachPoint.get(0);

        for (int i = 0; i < path.size(); i++) {
            Node node = path.get(i);

 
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
                points.add(new PointWithInfo(node.getX(), node.getY(), PointType.PICKING, currentProducts));

                productPointIndex++;
                if (productPointIndex < productsAtEachPoint.size()) {
                    currentProducts = productsAtEachPoint.get(productPointIndex);
                } else {
                    currentProducts = new ArrayList<>();
                }
            } else {
                points.add(new PointWithInfo(node.getX(), node.getY(), PointType.PATH, null));
            }
        }

        return points;
    }




    public static String generateTextVisualization(RouteWithProducts routeWithProducts, Node startNode, List<Product> products) {
 
        char[][] map = new char[15][26];
        for (int i = 0; i < 15; i++) {
            for (int j = 0; j < 26; j++) {
 
                switch (WarehouseLayoutService.WAREHOUSE_GRID[i][j]) {
                    case 0:  // STATN Start/EndpointArea
                        map[i][j] = 'S';
                        break;
                    case 1:  // AISLE Channels
                        map[i][j] = '.';
                        break;
                    case 2:  // SHELF Garment
                        map[i][j] = '#';
                        break;
                    case 3:  // POINT Pickingpoints
                        map[i][j] = 'O';
                        break;
                    default:
                        map[i][j] = '.';
                        break;
                }
            }
        }

 
        List<Node> path = routeWithProducts.getPath();
        for (Node node : path) {
            if (node.getX() >= 0 && node.getX() < 15 && node.getY() >= 0 && node.getY() < 26) {
                map[node.getX()][node.getY()] = '*'; 
            }
        }

 
        if (startNode.getX() >= 0 && startNode.getX() < 15 && startNode.getY() >= 0 && startNode.getY() < 26) {
            map[startNode.getX()][startNode.getY()] = 'S'; 
        }

 
        List<List<Product>> productsAtEachPoint = routeWithProducts.getProductsAtEachPoint();
        for (List<Product> productGroup : productsAtEachPoint) {
            if (!productGroup.isEmpty()) {
                Product firstProduct = productGroup.get(0);
                Location location = firstProduct.getLocation();
                Grid shelfGrid = WarehouseLayoutService.findShelfGrid(location);
                Grid pickingPoint = WarehouseLayoutService.findNearestPickingPoint(shelfGrid, startNode);

                if (pickingPoint.getX() >= 0 && pickingPoint.getX() < 15 &&
                        pickingPoint.getY() >= 0 && pickingPoint.getY() < 26) {
                    map[pickingPoint.getX()][pickingPoint.getY()] = 'P'; 
                }
            }
        }

 
        StringBuilder visualization = new StringBuilder();

 
        visualization.append("    ");
        for (int x = 0; x < 26; x++) {
            visualization.append(String.format("%2d", x % 10));
        }
        visualization.append("\n");

 
        for (int y = 0; y < 15; y++) {
            visualization.append(String.format("%2d: ", y));
            for (int x = 0; x < 26; x++) {
                visualization.append(" ").append(map[y][x]);
            }
            visualization.append("\n");
        }

 
        visualization.append("\nLegend:\n");
        visualization.append("S - Start/EndpointArea\n");
        visualization.append(". - Channels\n");
        visualization.append("# - Garment\n");
        visualization.append("O - Pickingpoints\n");
        visualization.append("* - PathPoint\n");
        visualization.append("P - Pickingpoints(Access inPath)\n");

        return visualization.toString();
    }




    public enum PointType {
        START,      // StartPoint
        PATH,       // PathPoint
        PICKING     // Pickingpoints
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




    public static class PointWithInfo {
        private int x;
        private int y;
        private PointType type;
        private List<Product> products;

        public PointWithInfo(int x, int y, PointType type, List<Product> products) {
            this.x = x;
            this.y = y;
            this.type = type;
            this.products = products;
        }

        // Getters
        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public PointType getType() {
            return type;
        }

        public List<Product> getProducts() {
            return products;
        }

        @Override
        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(String.format("Point(%d,%d) Type:%s", x, y, type));
            if (products != null && !products.isEmpty()) {
                sb.append(" Products:[");
                for (int i = 0; i < products.size(); i++) {
                    if (i > 0) sb.append(", ");
                    Product p = products.get(i);
                    sb.append(String.format("%s(Okay.%d,Columns%d)", p.getName(),
                            p.getLocation().getLine(), p.getLocation().getCol()));
                }
                sb.append("]");
            }
            return sb.toString();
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
