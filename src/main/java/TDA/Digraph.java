package TDA;

import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;

public class Digraph<V, E> implements Graph<V, E> {

    private class VertexImpl<V2> implements Vertex<V2> {
        private V2 element;
        private Map<Vertex<V2>, Edge<E>> outgoing;
        private Map<Vertex<V2>, Edge<E>> incoming;

        public VertexImpl(V2 elem) {
            element = elem;
            outgoing = new HashMap<>();
            incoming = new HashMap<>();
        }

        public V2 getElement() {
            return element;
        }

        public Map<Vertex<V2>, Edge<E>> getOutgoing() {
            return outgoing;
        }

        public Map<Vertex<V2>, Edge<E>> getIncoming() {
            return incoming;
        }
    }

    private class EdgeImpl<E2> implements Edge<E2> {
        private E2 element;
        private Vertex<V> origin;
        private Vertex<V> destination;

        public EdgeImpl(Vertex<V> u, Vertex<V> v, E2 elem) {
            origin = u;
            destination = v;
            element = elem;
        }

        public E2 getElement() {
            return element;
        }

        public Vertex<V> getOrigin() {
            return origin;
        }

        public Vertex<V> getDestination() {
            return destination;
        }
    }

    private Map<Vertex<V>, VertexImpl<V>> vertices;
    private ArrayList<Edge<E>> edges;

    public Digraph() {
        vertices = new HashMap<>();
        edges = new ArrayList<>();
    }

    @Override
    public int numVertices() {
        return vertices.size();
    }

    @Override
    public int numEdges() {
        return edges.size();
    }

    @Override
    public Iterable<Vertex<V>> vertices() {
        return vertices.keySet();
    }

    @Override
    public Iterable<Edge<E>> edges() {
        return edges;
    }

    @Override
    public int outDegree(Vertex<V> v) {
        VertexImpl<V> vert = validateVertex(v);
        return vert.getOutgoing().size();
    }

    @Override
    public int inDegree(Vertex<V> v) {
        VertexImpl<V> vert = validateVertex(v);
        return vert.getIncoming().size();
    }

    @Override
    public Iterable<Edge<E>> outgoingEdges(Vertex<V> v) {
        VertexImpl<V> vert = validateVertex(v);
        return vert.getOutgoing().values();
    }

    @Override
    public Iterable<Edge<E>> incomingEdges(Vertex<V> v) {
        VertexImpl<V> vert = validateVertex(v);
        return vert.getIncoming().values();
    }

    @Override
    public Edge<E> getEdge(Vertex<V> u, Vertex<V> v) {
        VertexImpl<V> origin = validateVertex(u);
        return origin.getOutgoing().get(v);
    }

    @Override
    public Vertex<V>[] endVertices(Edge<E> e) {
        EdgeImpl<E> edge = validateEdge(e);
        return (Vertex<V>[]) new Vertex[] { edge.getOrigin(), edge.getDestination() };
    }

    @Override
    public Vertex<V> opposite(Vertex<V> v, Edge<E> e) {
        EdgeImpl<E> edge = validateEdge(e);
        if (edge.getOrigin() == v) return edge.getDestination();
        else if (edge.getDestination() == v) return edge.getOrigin();
        else throw new IllegalArgumentException("Vertex not incident to edge");
    }

    @Override
    public Vertex<V> insertVertex(V element) {
        VertexImpl<V> v = new VertexImpl<>(element);
        vertices.put(v, v);
        return v;
    }

    @Override
    public Edge<E> insertEdge(Vertex<V> u, Vertex<V> v, E element) {
        VertexImpl<V> origin = validateVertex(u);
        VertexImpl<V> dest = validateVertex(v);

        if (origin.getOutgoing().containsKey(v)) {
            throw new IllegalArgumentException("Edge already exists between these vertices");
        }

        EdgeImpl<E> edge = new EdgeImpl<>(u, v, element);
        origin.getOutgoing().put(v, edge);
        dest.getIncoming().put(u, edge);
        edges.add(edge);

        return edge;
    }

    @Override
    public void removeVertex(Vertex<V> v) {
        VertexImpl<V> vert = validateVertex(v);

        // Elimina las aristas asociadas
        for (Edge<E> e : new ArrayList<>(vert.getOutgoing().values())) {
            removeEdge(e);
        }
        for (Edge<E> e : new ArrayList<>(vert.getIncoming().values())) {
            removeEdge(e);
        }

        vertices.remove(v);
    }

    @Override
    public void removeEdge(Edge<E> e) {
        EdgeImpl<E> edge = validateEdge(e);
        VertexImpl<V> origin = validateVertex(edge.getOrigin());
        VertexImpl<V> dest = validateVertex(edge.getDestination());

        origin.getOutgoing().remove(dest);
        dest.getIncoming().remove(origin);

        edges.remove(edge);
    }

    private VertexImpl<V> validateVertex(Vertex<V> v) {
        if (!(v instanceof VertexImpl)) throw new IllegalArgumentException("Invalid vertex");
        if (!vertices.containsKey(v)) throw new IllegalArgumentException("Vertex does not belong to this graph");
        return (VertexImpl<V>) v;
    }

    private EdgeImpl<E> validateEdge(Edge<E> e) {
        if (!(e instanceof EdgeImpl)) throw new IllegalArgumentException("Invalid edge");
        if (!edges.contains(e)) throw new IllegalArgumentException("Edge does not belong to this graph");
        return (EdgeImpl<E>) e;
    }
}
