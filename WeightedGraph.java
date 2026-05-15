import java.util.*;

public class WeightedGraph<T> {
    private final Map<T, Vertex<T>> vertices;

    public WeightedGraph() {
        vertices = new HashMap<>();
    }

    public void addVertex(T data) {
        vertices.putIfAbsent(data, new Vertex<>(data));
    }

    public Vertex<T> getVertex(T data) {
        return vertices.get(data);
    }

    public void addEdge(T sourceData, T destData, double weight) {
        Vertex<T> source = vertices.get(sourceData);
        Vertex<T> dest = vertices.get(destData);
        if (source == null || dest == null) {
            throw new IllegalArgumentException("Vertex not found");
        }
        source.addAdjacentVertex(dest, weight);
    }

    public Collection<Vertex<T>> getAllVertices() {
        return vertices.values();
    }
}