import java.util.*;

public abstract class Search<T> {
    protected final WeightedGraph<T> graph;
    protected final Vertex<T> source;
    protected final Map<Vertex<T>, Vertex<T>> parent;
    protected final Map<Vertex<T>, Double> distance;

    public Search(WeightedGraph<T> graph, T sourceData) {
        this.graph = graph;
        this.source = graph.getVertex(sourceData);
        if (this.source == null) {
            throw new IllegalArgumentException("Source vertex not found");
        }
        this.parent = new HashMap<>();
        this.distance = new HashMap<>();
        compute();
    }

    protected abstract void compute();

    public List<T> pathTo(T targetData) {
        Vertex<T> target = graph.getVertex(targetData);
        if (target == null || !parent.containsKey(target)) {
            return Collections.emptyList();
        }
        LinkedList<T> path = new LinkedList<>();
        for (Vertex<T> v = target; v != null; v = parent.get(v)) {
            path.addFirst(v.getData());
        }
        return path;
    }

    public Double distanceTo(T targetData) {
        Vertex<T> target = graph.getVertex(targetData);
        return distance.getOrDefault(target, Double.POSITIVE_INFINITY);
    }
}