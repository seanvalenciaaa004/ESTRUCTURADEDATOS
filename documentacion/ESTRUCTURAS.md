# Estructuras de datos y complejidad

| Requisito | Implementación | Uso |
|---|---|---|
| Horarios | `boolean[7][24]` en `Aula` | Reserva y consulta de las horas de cada día. |
| Distancias | `int[N][N]` en `ServicioRutas` | Grafo no dirigido del campus y Dijkstra. |
| Notas | `Double[10][20]` en `Estudiante` | Diez semestres y veinte materias por semestre. |
| Facultades | `Facultad[5]` | Arreglo fijo de cinco facultades. |
| Prerrequisitos e historial | `ListaEnlazada<T>` propia | Lista enlazada con nodos. |
| Espera y batch | `Cola<T>` propia | Cola FIFO de nodos enlazados. |
| Deshacer/rehacer y reportes | `Pila<T>` | LIFO mediante `ArrayDeque`. |
| Índice de estudiantes | `HashMap<String, Estudiante>` | Búsqueda promedio O(1). |
| Aulas ordenadas | `TreeMap<String, Aula>` | Orden por nombre y operaciones O(log n). |

## Decisiones
Las matrices y arreglos obligatorios son arreglos nativos de Java. La lista enlazada y la cola son implementaciones propias para demostrar nodos y enlaces. La pila usa `ArrayDeque`, una estructura LIFO eficiente. Los comandos deshacer/rehacer implementan las dos direcciones de cada operación mediante la interfaz `Accion`, en lugar de ejecutar dos veces una misma función inversa.

## Complejidad aproximada
- HashMap: O(1) promedio.
- TreeMap: O(log n).
- Lista enlazada: O(n) para búsqueda y eliminación.
- Cola y pila: O(1) para operaciones de extremos.
- Consulta de horario: O(1); reserva: O(duración).
- Dijkstra con matriz: O(V²).

La explicación ampliada está en `JUSTIFICACION_ESTRUCTURAS.md`.
