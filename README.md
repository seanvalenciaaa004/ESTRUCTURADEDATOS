# Sistema de Gestión Académica y Planificación de Rutas de Aprendizaje

Proyecto académico en **Java 17 o superior**, orientado a objetos y de consola. No utiliza Spring Boot, Python ni una base de datos externa.

## Compilar y ejecutar

Windows PowerShell:
```powershell
$files = Get-ChildItem -Recurse src/main/java -Filter *.java | ForEach-Object { $_.FullName }
javac --release 17 -encoding UTF-8 -d out $files
java -cp out principal.Main
```

Linux/macOS:
```bash
mkdir -p out
javac --release 17 -encoding UTF-8 -d out $(find src/main/java -name "*.java")
java -cp out principal.Main
```

## Funcionalidades
- Gestión de estudiantes y materias.
- Prerrequisitos validados por nota individual (aprobación >= 3.0) y detección de ciclos.
- Cola de espera FIFO con promoción automática al liberar cupo.
- Horarios por aula y reserva/liberación reversible.
- Rutas de campus mediante matriz de adyacencia y Dijkstra.
- Reportes por semestre, promedios y materias reprobadas.
- Deshacer/rehacer para inscripción, cancelación, notas, horarios y eliminación de estudiantes.
- Procesamiento CSV secuencial y navegación de reportes.

## Estructuras obligatorias
- HashMap<String, Estudiante>: índice de estudiantes por ID.
- TreeMap<String, Aula>: aulas ordenadas por nombre.
- boolean[7][24]: horario de cada aula.
- int[N][N]: matriz de distancias del campus.
- Double[10][20]: notas por estudiante.
- Facultad[5]: arreglo fijo.
- Lista enlazada propia, cola FIFO propia y pilas LIFO.

## Documentación
- [Manual de usuario (Markdown)](documentacion/MANUAL_USUARIO.md)
- [Justificación de estructuras (Markdown)](documentacion/JUSTIFICACION_ESTRUCTURAS.md)
- [Diagrama UML editable PlantUML](documentacion/DIAGRAMA_CLASES.puml)
- [Descripción de diagramas](documentacion/DIAGRAMAS.md)
- [Guion de presentación de máximo 10 minutos](documentacion/GUIA_PRESENTACION.md)
- [CSV de ejemplo](ejemplos/inscripciones.csv)

Los PDF de manual, justificación y diagrama UML se entregan también como archivos descargables adjuntos a la entrega.

## Pruebas
Pruebas de regresión sin bibliotecas externas en src/test/java/PruebasSistema.java. GitHub Actions compila con Java 17 y ejecuta las pruebas en cada push a la rama de entrega.

```bash
mkdir -p out
javac --release 17 -encoding UTF-8 -d out $(find src/main/java -name "*.java")
javac --release 17 -encoding UTF-8 -cp out -d out $(find src/test/java -name "*.java")
java -ea -cp out PruebasSistema
```

## Alcance
Los datos se mantienen en memoria y se pierden al cerrar el programa. El CSV es un mecanismo de carga batch, no persistencia general.
