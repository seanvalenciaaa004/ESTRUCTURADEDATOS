# Manual de usuario

## Requisitos
- JDK 17 o superior.
- Consola de comandos.
- No requiere Spring Boot, servidor ni base de datos.

## Compilación y ejecución
Desde la raíz del repositorio:

Linux/macOS:
```bash
mkdir -p out
javac --release 17 -encoding UTF-8 -d out $(find src/main/java -name "*.java")
java -cp out principal.Main
```

Windows PowerShell:
```powershell
$files = Get-ChildItem -Recurse src/main/java -Filter *.java | ForEach-Object { $_.FullName }
javac --release 17 -encoding UTF-8 -d out $files
java -cp out principal.Main
```

## Opciones del menú
1. Registrar estudiante: nombre, ID, correo y semestre (1-10).
2. Buscar estudiante por ID.
3. Listar estudiantes.
4. Eliminar estudiante (se puede deshacer).
5. Crear materia con código, nombre, cupo y créditos.
6. Agregar prerrequisito; no se permiten ciclos.
7. Consultar prerrequisitos de una materia.
8. Inscribir estudiante. Si el cupo está lleno, se incorpora a la cola FIFO.
9. Cancelar inscripción. El primer estudiante en espera recibe automáticamente el cupo.
10. Mostrar cola de espera.
11. Reservar horario de aula. Días: 0 domingo, 1 lunes, ..., 6 sábado. Horas: 0-23.
12. Liberar horario.
13. Consultar disponibilidad.
14. Agregar conexión entre edificios. La aplicación inicia con cinco edificios.
15. Calcular la ruta más corta con Dijkstra.
16. Registrar nota (escala 0.0-5.0).
17. Ver reporte académico completo, promedios y materias reprobadas (nota menor que 3.0).
18. Navegar atrás/adelante entre reportes.
19. Deshacer la última operación.
20. Rehacer la operación deshecha.
21. Procesar solicitudes CSV.
22. Salir.

## Formato CSV
Un registro por línea, sin encabezado:
```csv
idEstudiante,codigoMateria
2024001,CALC101
2024002,FIS101
```
El sistema encola todas las filas y procesa secuencialmente. El resumen separa éxitos y errores con su motivo.

## Deshacer/rehacer
Se registran acciones para inscripción, cancelación, eliminación de estudiante, reserva/liberación de horario y registro de notas. Si la pila correspondiente está vacía, se informa mediante `PilaDeshacerVaciaException`.

## Notas
- Los datos académicos viven en memoria y se pierden al cerrar el programa.
- Las aulas se crean al reservar por primera vez y quedan ordenadas por nombre en el TreeMap.
- Los prerrequisitos se consideran aprobados con una nota individual igual o superior a 3.0.
