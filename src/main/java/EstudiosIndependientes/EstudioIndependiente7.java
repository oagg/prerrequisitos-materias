package EstudiosIndependientes;

import TDA.Digraph;

import TDA.Vertex;

public class EstudioIndependiente7 {

    public static void main(String[] args) {

         EI7Materia progra2 = new EI7Materia("Programación 2", 12345, "Docente A");
         EI7Materia ed = new EI7Materia("Estructuras de Datos", 23456, "Docente B");
         EI7Materia so = new EI7Materia("Sistemas Operativos", 34567, "Docente C");
         EI7Materia basesDeDatos = new EI7Materia("Bases de Datos", 45678, "Docente B");
         EI7Materia redes = new EI7Materia("Redes", 56789, "Docente D");

         Digraph<EI7Materia, Void> courseGraph = new Digraph<>();

         Vertex<EI7Materia> vProgra2 = courseGraph.insertVertex(progra2);
         Vertex<EI7Materia> vEd = courseGraph.insertVertex(ed);
         Vertex<EI7Materia> vSo = courseGraph.insertVertex(so);
         Vertex<EI7Materia> vBasesDeDatos = courseGraph.insertVertex(basesDeDatos);
         Vertex<EI7Materia> vRedes = courseGraph.insertVertex(redes);

         courseGraph.insertEdge(vProgra2, vEd, null);
         courseGraph.insertEdge(vEd, vSo, null);
         courseGraph.insertEdge(vSo, vBasesDeDatos, null);
         courseGraph.insertEdge(vProgra2, vRedes, null);


         EI7LigasDeMaterias.displayPrerequisites(courseGraph);

         EI7LigasDeMaterias.displayTopologicalOrder(courseGraph);

    }
}
