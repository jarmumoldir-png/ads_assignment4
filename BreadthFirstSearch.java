import java.util.*;

public class BreadthFirstSearch<T> extends Search<T> {
    public BreadthFirstSearch(WeightedGraph<T> graph, T sourceData) {
        super(graph, sourceData);
    }

    @Override
    protected void compute() {
        Queue<Vertex<T>> queue = new LinkedList<>();
        queue.add(source);
        distance.put(source, 0.0);
        parent.put(source, null);

        while (!queue.isEmpty()) {
            Vertex<T> current = queue.poll();
            for (Vertex<T> neighbor : current.getAdjacentVertices().keySet()) {
                if (!distance.containsKey(neighbor)) {
                    distance.put(neighbor, distance.get(current) + 1);
                    parent.put(neighbor, current);
                    queue.add(neighbor);
                }
            }
        }
    }
}