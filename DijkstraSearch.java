import java.util.*;

public class DijkstraSearch<T> extends Search<T> {
    public DijkstraSearch(WeightedGraph<T> graph, T sourceData) {
        super(graph, sourceData);
    }

    @Override
    protected void compute() {
        PriorityQueue<Vertex<T>> pq = new PriorityQueue<>(
                Comparator.comparingDouble(v -> distance.get(v))
        );

        for (Vertex<T> v : graph.getAllVertices()) {
            distance.put(v, Double.POSITIVE_INFINITY);
        }
        distance.put(source, 0.0);
        pq.add(source);

        while (!pq.isEmpty()) {
            Vertex<T> current = pq.poll();
            for (Map.Entry<Vertex<T>, Double> entry : current.getAdjacentVertices().entrySet()) {
                Vertex<T> neighbor = entry.getKey();
                double weight = entry.getValue();
                double newDist = distance.get(current) + weight;
                if (newDist < distance.get(neighbor)) {
                    distance.put(neighbor, newDist);
                    parent.put(neighbor, current);
                    pq.add(neighbor);
                }
            }
        }
    }
}