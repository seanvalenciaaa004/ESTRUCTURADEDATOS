# Sistema de Gestión Académica y Planificación de Rutas de Aprendizaje

Proyecto de consola en **Java 17+**. No utiliza Spring Boot, Python ni bases de datos externas. Los datos se conservan en memoria durante la ejecución.

## Compilar y ejecutar
Linux/macOS:
```bash
javac -encoding UTF-8 -d out $(find src/main/java -name '*.java')
java -cp out principal.Main
```
Windows PowerShell:
```powershell
$files = Get-ChildItem -Recurse src/main/java -Filter *.java | ForEach-Object { $_.FullName }
javac -encoding UTF-8 -d out $files
java -cp out principal.Main
```

## Estructuras incluidas
- `HashMap<String, Estudiante>` para localizar estudiantes por ID.
- `TreeMap<String, Aula>` para ordenar aulas por nombre.
- `boolean[7][24]` para disponibilidad horaria de cada aula.
- `int[N][N]` para distancias no dirigidas entre edificios y Dijkstra.
- `Double[10][20]` para calificaciones por semestre.
- `Facultad[5]` como arreglo fijo.
- Lista enlazada propia para prerrequisitos e historial.
- Cola FIFO propia para espera y solicitudes CSV.
- Pila para historial de acciones y navegación de reportes.

## Paquetes
`modelo`, `estructuras`, `excepciones`, `servicios` y `principal`.

## Formato CSV
Una solicitud por línea: `idEstudiante,codigoMateria`. No incluir encabezado.

## Estado del desarrollo
La rama de trabajo contiene el modelo, las estructuras, las excepciones, los servicios de rutas, inscripción, CSV y el menú de consola. Algunas operaciones de deshacer/rehacer requieren completar acciones inversas específicas antes de considerarse totalmente implementadas. No se ha configurado persistencia en disco.
