# Prerrequisitos de materias

Proyecto académico de Estructuras de Datos en Java que representa prerrequisitos mediante **grafos dirigidos**, calcula su **cierre transitivo** y obtiene un **ordenamiento topológico** de las materias.

## Funcionalidades

- Representar materias con nombre, NRC y docente.
- Registrar dependencias: una arista `A → B` significa que A es prerrequisito de B.
- Mostrar los prerrequisitos directos e indirectos.
- Obtener un orden en el que cada materia aparezca después de sus prerrequisitos.
- Rechazar un ordenamiento topológico si las dependencias contienen un ciclo.

## Ejemplo

```text
Programación 2 → Estructuras de Datos → Sistemas Operativos → Bases de Datos
      └──────→ Redes
```

El cierre transitivo añade relaciones indirectas, como `Programación 2 → Bases de Datos`. Un orden válido es:

```text
Programación 2 → Redes → Estructuras de Datos → Sistemas Operativos → Bases de Datos
```

Puede haber varios órdenes válidos: Redes también puede aparecer después de otras materias, siempre que vaya después de Programación 2. El orden concreto de impresión puede variar.

Las materias, docentes y dependencias son datos de demostración; no representan una malla curricular oficial ni un plan por semestres.

## Requisitos

- JDK 17 o superior.
- Maven 3.6.3 o superior si se usa la opción Maven.

La aplicación solo utiliza la biblioteca estándar de Java.

## Ejecutar con Maven

```sh
mvn clean package
java -jar target/prerrequisitos-materias-1.0.0.jar
```

## Ejecutar sin Maven

Desde la raíz del repositorio, en macOS o Linux:

```sh
mkdir -p out
javac --release 17 -encoding UTF-8 -d out src/main/java/TDA/*.java src/main/java/EstudiosIndependientes/*.java
java -cp out EstudiosIndependientes.EstudioIndependiente7
```

La demostración muestra las relaciones antes y después del cierre transitivo y un orden topológico para las cinco materias.

## Verificación

```sh
sh scripts/test.sh
```

Las pruebas comprueban que cada prerrequisito precede a su materia, que se conservan las materias aisladas, que el cierre añade solo las relaciones esperadas y que los ciclos se rechazan. También cubren un grafo vacío y un ciclo de una sola materia. Se ejecutan sin bibliotecas externas.

## Organización

- `src/main/java/EstudiosIndependientes/EI7Materia.java`: modelo de materia.
- `src/main/java/EstudiosIndependientes/EI7LigasDeMaterias.java`: presentación de dependencias y ordenamiento.
- `src/main/java/EstudiosIndependientes/EstudioIndependiente7.java`: ejemplo ejecutable.
- `src/main/java/TDA/`: grafo dirigido y estructuras auxiliares del material del curso.
- `src/main/java/TDA/GraphsAlgorithm.java`: únicamente cierre transitivo y ordenamiento topológico.
- `src/test/java/EstudiosIndependientes/PrerrequisitosTest.java`: pruebas ejecutables.

## Procedencia y alcance

Extraído del ejercicio 7 del proyecto local `ED_1429`. Se conservan las estructuras necesarias y se omiten algoritmos ajenos al ejercicio. Se añadió la detección de un resultado topológico incompleto para rechazar ciclos y se sustituyeron los nombres de docentes por etiquetas de ejemplo.

Las estructuras auxiliares proceden del material local del curso y no se presentan como implementaciones originales del autor del proyecto. Consulta [REFERENCIAS.md](REFERENCIAS.md).

El cierre transitivo modifica el grafo recibido, añadiendo aristas. La aplicación usa datos en memoria, no incluye menú interactivo, inscripción, cupos ni persistencia. Las pruebas se centran en los algoritmos utilizados, no en todas las operaciones auxiliares de `TDA`.
