package TDA;

/** Algoritmos extraídos del material local del curso para este ejercicio. */
public class GraphsAlgorithm {
    public static <V, E> void transitiveClosure(Graph<V, E> g) {
          for (Vertex<V> k : g.vertices())
              for (Vertex<V> i : g.vertices())
                  // verifica que exista la arista (i, k) en el cierre parcial
                  if (i != k && g.getEdge(i, k) != null)
                      for (Vertex<V> j : g.vertices())
                          // verifica que exista la arista (k, j) en el cierre parcial
                          if (i != j && j != k && g.getEdge(k, j) != null)
                              // si (i, j) no está incluida, agrégala al cierre
                              if (g.getEdge(i, j) == null)
                                  g.insertEdge(i, j, null);
      }

    public static <V, E> PositionalList<Vertex<V>> topologicalSort(Graph<V, E> g) {
          // lista de vértices colocados en orden topológico
          PositionalList<Vertex<V>> topo = new LinkedPositionalList<>();
          // contenedor de vértices que no tienen restricciones pendientes
          Stack<Vertex<V>> ready = new LinkedStack<>();
          // mapa que lleva el control del grado de entrada restante para cada vértice
          Map<Vertex<V>, Integer> inCount = new ProbeHashMap<>();
          for (Vertex<V> u : g.vertices()) {
              inCount.put(u, g.inDegree(u));           // inicializa con el grado de entrada real
              if (inCount.get(u) == 0)                 // si `u` no tiene aristas entrantes,
                  ready.push(u);                       // está libre de restricciones
          }
          while (!ready.isEmpty()) {
              Vertex<V> u = ready.pop();
              topo.addLast(u);
              for (Edge<E> e : g.outgoingEdges(u)) {   // considera todos los vecinos salientes de `u`
                  Vertex<V> v = g.opposite(u, e);
                  inCount.put(v, inCount.get(v) - 1);  // `v` tiene una restricción menos sin `u`
                  if (inCount.get(v) == 0)
                      ready.push(v);
              }
          }
          if (topo.size() != g.numVertices()) {
              throw new IllegalArgumentException("Los prerrequisitos contienen un ciclo; no existe un orden topológico.");
          }
          return topo;
      }
}
