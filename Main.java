public class Main {
    public static void main(String[] args) {
        WeightedGraph<String> graph = new WeightedGraph<>();

        // Add vertices
        graph.addVertex("A");
        graph.addVertex("B");
        graph.addVertex("C");
        graph.addVertex("D");
        graph.addVertex("E");

        // Add weighted edges
        graph.addEdge("A", "B", 2.0);
        graph.addEdge("A", "C", 5.0);
        graph.addEdge("B", "D", 3.0);
        graph.addEdge("C", "D", 1.0);
        graph.addEdge("C", "E", 4.0);
        graph.addEdge("D", "E", 2.0);

        // BFS (shortest path by number of edges)
        Search<String> bfs = new BreadthFirstSearch<>(graph, "A");
        System.out.println("BFS from A to E:");
        System.out.println("Path: " + bfs.pathTo("E"));
        System.out.println("Distance (edges): " + bfs.distanceTo("E"));

        // Dijkstra (shortest path by total weight)
        Search<String> dijkstra = new DijkstraSearch<>(graph, "A");
        System.out.println("\nDijkstra from A to E:");
        System.out.println("Path: " + dijkstra.pathTo("E"));
        System.out.println("Total weight: " + dijkstra.distanceTo("E"));
    }
}