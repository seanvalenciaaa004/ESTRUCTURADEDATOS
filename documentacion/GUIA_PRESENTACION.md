# Guion de presentacion (maximo 10 minutos)

Este guion organiza una demostracion breve del menu de 22 opciones. Preparar previamente el JDK 17, compilar el proyecto y tener un CSV de prueba. Usar datos ficticios.

| Tiempo | Demostracion |
|---|---|
| 0:00-0:40 | Presentar objetivo, Java 17 y estructuras obligatorias. |
| 0:40-1:40 | Registrar, buscar y listar dos estudiantes (opciones 1, 2 y 3). |
| 1:40-2:50 | Crear dos materias, agregar prerrequisito y demostrar nota >= 3.0 (opciones 5, 6, 7 y 16). |
| 2:50-4:00 | Llenar una materia, enviar otro estudiante a espera y cancelar para mostrar promocion FIFO (8, 9 y 10). |
| 4:00-5:00 | Reservar, consultar, provocar conflicto y liberar horario (11, 12 y 13). |
| 5:00-5:50 | Mostrar cinco edificios y calcular ruta minima; agregar conexion (14 y 15). |
| 5:50-6:50 | Ver reporte, promedios, reprobadas y navegar atras/adelante (17 y 18). |
| 6:50-8:10 | Deshacer y rehacer nota, inscripcion y reserva (19 y 20). |
| 8:10-9:10 | Procesar ejemplos/inscripciones.csv y explicar exitos/fallos (21). |
| 9:10-9:40 | Eliminar estudiante y deshacer baja (4 y 19). |
| 9:40-10:00 | Salir del programa (22). |

## Preparacion
1. Compilar desde la raiz siguiendo el README.
2. Registrar estudiantes de prueba con IDs unicos.
3. Crear CALC101 con cupo 1 y CALC102 con cupo 2.
4. Registrar una nota aprobatoria en CALC101 antes de demostrar el prerrequisito de CALC102.
5. Usar ejemplos/inscripciones.csv para el batch. Si se usan IDs distintos, editar el archivo antes de iniciar.
6. Explicar que los datos se mantienen en memoria y se pierden al cerrar.

## Recomendaciones para la defensa
- Explicar con palabras propias como funciona la lista enlazada, la cola FIFO y las pilas.
- Identificar Persona, Estudiante y Profesor para demostrar herencia y sobrescritura.
- Mostrar boolean[7][24], int[N][N], Double[10][20], Facultad[5], HashMap y TreeMap.
- No mostrar datos personales reales ni credenciales.
