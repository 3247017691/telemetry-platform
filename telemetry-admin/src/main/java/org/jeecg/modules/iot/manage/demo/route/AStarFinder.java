package org.jeecg.modules.iot.manage.demo.route;

import org.jeecg.modules.iot.manage.demo.route.dto.GridType;
import org.jeecg.modules.iot.manage.demo.route.dto.Node;

import java.util.*;

/**
 * A*AlgorithmPathPlanning
 *
 * @author muht
 * @date 2025/8/9 16:38
 */
public class AStarFinder {




    public static List<Node> aStarSearch(int[][] grid, Node start, Node end) {
 
        PriorityQueue<Node> open = new PriorityQueue<>(Comparator.comparingDouble(n -> n.getF()));
        Map<String, Node> nodeCache = new HashMap<>();
 
        Set<String> closed = new HashSet<>();

        start.setG(0.0);
        start.setH(heuristic(start, end));
        start.setF(start.getG() + start.getH());
        open.add(start);

        while (!open.isEmpty()) {
            Node current = open.poll();

 
            if (current.getX() == end.getX() && current.getY() == end.getY()){
                current.setLocation(end.getLocation());
                return reconstructPath(current);

            }

            closed.add(current.getX() + "," + current.getY());

 
            for (int[] dir : new int[][]{{0, 1}, {1, 0}, {0, -1}, {-1, 0}}) {
                int nx = current.getX() + dir[0];
                int ny = current.getY() + dir[1];
                String nodeKey = nx + "," + ny;

 
                if (nx < 0 || ny < 0 || nx >= grid.length || ny >= grid[0].length || grid[nx][ny] == GridType.SHELF) {
                    continue;
                }

 
                if (closed.contains(nx + "," + ny)) {
                    continue;
                }

                Node neighbor;
                if (nodeCache.containsKey(nodeKey)) {
                    neighbor = nodeCache.get(nodeKey);
                } else {
                    neighbor = new Node(nx, ny);
                    nodeCache.put(nodeKey, neighbor);
                }

 
                double tentativeG = current.getG() + distance(current, neighbor);

 
                if (!open.contains(neighbor) || tentativeG < neighbor.getG()) {
                    neighbor.setParent(current);
                    neighbor.setG(tentativeG);
                    neighbor.setH(heuristic(neighbor, end));
                    neighbor.setF(neighbor.getG() + neighbor.getH());

                    if (!open.contains(neighbor)) {
                        open.add(neighbor);
                    } else {
 
                        open.remove(neighbor);
                        open.add(neighbor);
                    }
                }
            }
        }
        return Collections.emptyList(); 
    }









    private static double heuristic(Node a, Node b) {
        return distance(a, b);
    }









    public static double distance(Node a, Node b) {
        return Math.abs(a.getX() - b.getX()) + Math.abs(a.getY() - b.getY());
    }







    private static List<Node> reconstructPath(Node node) {
        List<Node> path = new ArrayList<>();
        while (node != null) {
            path.add(node);
            node = node.getParent();
        }
        Collections.reverse(path);
        return path;
    }






    public static void printPath(List<Node> path) {
 
        System.out.println("BestPath");
        for (Node node : path) {
            System.out.printf("-> (%d,%d) "+(node.getLocation()!=null?node.getLocation():""), node.getX(), node.getY());
        }
    }
}
