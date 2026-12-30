package EstudiosIndependientes;

import java.util.HashMap;
import java.util.Map;
import TDA.Digraph;
import TDA.Edge;
import TDA.GraphsAlgorithm;
import TDA.Vertex;

/** Comprobaciones ejecutables sin dependencias externas. */
public class PrerrequisitosTest {
    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }

    private static <V, E> void validateOrder(Digraph<V, E> graph) {
        Map<Vertex<V>, Integer> positions = new HashMap<>();
        int index = 0;
        for (Vertex<V> vertex : GraphsAlgorithm.topologicalSort(graph)) {
            check(positions.put(vertex, index++) == null, "Una materia no debe repetirse");
        }
        check(positions.size() == graph.numVertices(), "El orden debe incluir todas las materias");
        for (Edge<E> edge : graph.edges()) {
            Vertex<V>[] ends = graph.endVertices(edge);
            check(positions.get(ends[0]) < positions.get(ends[1]),
                    "Cada prerrequisito debe aparecer antes de su materia");
        }
    }

    private static void expectCycle(Digraph<String, Void> graph) {
        try {
            GraphsAlgorithm.topologicalSort(graph);
        } catch (IllegalArgumentException expected) {
            return;
        }
        throw new AssertionError("Se debe rechazar un ciclo");
    }

    public static void main(String[] args) {
        Digraph<String, Void> graph = new Digraph<>();
        Vertex<String> programming = graph.insertVertex("Programación");
        Vertex<String> structures = graph.insertVertex("Estructuras");
        Vertex<String> systems = graph.insertVertex("Sistemas");
        Vertex<String> databases = graph.insertVertex("Bases");
        Vertex<String> networks = graph.insertVertex("Redes");
        Vertex<String> isolated = graph.insertVertex("Aislada");
        graph.insertEdge(programming, structures, null);
        graph.insertEdge(structures, systems, null);
        graph.insertEdge(systems, databases, null);
        graph.insertEdge(programming, networks, null);
        validateOrder(graph);
        check(graph.numEdges() == 4, "Ordenar no debe alterar las dependencias");
        GraphsAlgorithm.transitiveClosure(graph);
        check(graph.numEdges() == 7, "El cierre debe añadir tres dependencias indirectas");
        check(graph.getEdge(programming, systems) != null, "Falta Programación → Sistemas");
        check(graph.getEdge(programming, databases) != null, "Falta Programación → Bases");
        check(graph.getEdge(structures, databases) != null, "Falta Estructuras → Bases");
        check(graph.getEdge(databases, programming) == null, "No se deben invertir dependencias");
        check(graph.inDegree(isolated) == 0 && graph.outDegree(isolated) == 0,
                "Una materia aislada debe seguir aislada");
        validateOrder(graph);
        GraphsAlgorithm.transitiveClosure(graph);
        check(graph.numEdges() == 7, "Repetir el cierre no debe crear duplicados");
        validateOrder(new Digraph<String, Void>());

        Digraph<String, Void> cycle = new Digraph<>();
        Vertex<String> a = cycle.insertVertex("A");
        Vertex<String> b = cycle.insertVertex("B");
        cycle.insertVertex("Independiente");
        cycle.insertEdge(a, b, null);
        cycle.insertEdge(b, a, null);
        expectCycle(cycle);
        Digraph<String, Void> self = new Digraph<>();
        Vertex<String> vertex = self.insertVertex("Materia");
        self.insertEdge(vertex, vertex, null);
        expectCycle(self);
        System.out.println("OK: orden topológico, cierre transitivo, materias aisladas y ciclos.");
    }
}
