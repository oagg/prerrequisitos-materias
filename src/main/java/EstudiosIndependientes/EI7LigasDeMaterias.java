package EstudiosIndependientes;

import TDA.Digraph;
import TDA.Edge;
import TDA.GraphsAlgorithm;
import TDA.Vertex;

public class EI7LigasDeMaterias {

    public static <V, E> void displayPrerequisites(Digraph<V, E> courseGraph) {
        System.out.println("Relación de prerequisitos (antes del cierre transitivo):");
        for (Edge<E> edge : courseGraph.edges()) {
            Vertex<V>[] vertices = courseGraph.endVertices(edge);
            System.out.println(vertices[0].getElement() + " → " + vertices[1].getElement());
      }

        GraphsAlgorithm.transitiveClosure(courseGraph);

        System.out.println("\nRelación de prerequisitos (después del cierre transitivo):");
        for (Edge<E> edge : courseGraph.edges()) {
            Vertex<V>[] vertices = courseGraph.endVertices(edge);
            System.out.println(vertices[0].getElement() + " → " + vertices[1].getElement());
        }
    }

    public static <V, E> void displayTopologicalOrder(Digraph<V, E> courseGraph) {
        Iterable<Vertex<V>> topoSort = GraphsAlgorithm.topologicalSort(courseGraph);

        System.out.println("\nOrden topológico (plan de estudios):");
        for (Vertex<V> course : topoSort) {
            System.out.print(course.getElement() + " → ");
        }
        System.out.println("FIN");
    }
}
