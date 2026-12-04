# Justificación de estructuras de datos

| Requisito del enunciado | Estructura implementada | Propósito |
|---|---|---|
| Índice de estudiantes | `HashMap<String, Estudiante>` | Búsqueda por ID en tiempo promedio constante. |
| Aulas ordenadas | `TreeMap<String, Aula>` | Mantener aulas ordenadas por nombre. |
| Horarios | `boolean[7][24]` | Siete días y 24 horas por aula. `true` indica ocupación. |
| Distancias | `int[N][N]` | Matriz de adyacencia de grafo no dirigido; cero indica ausencia de conexión. |
| Notas | `Double[10][20]` | Diez semestres, hasta veinte materias por semestre. |
| Facultades | `Facultad[5]` | Capacidad fija de cinco elementos. |
| Prerrequisitos e historial | Lista simplemente enlazada propia | Recorrido secuencial y nodos enlazados. |
| Espera y procesamiento batch | Cola FIFO propia | Atiende solicitudes en orden de llegada. |
| Deshacer/rehacer y reportes | Pila LIFO | Mantiene el orden de operaciones y navegación. |

Las matrices y arreglos se construyen con arreglos nativos de Java, tal como exige el documento. Las listas y colas propias permiten evidenciar nodos y operaciones básicas. La pila utiliza `ArrayDeque` de Java como implementación LIFO.

## Complejidad
- `HashMap`: O(1) promedio para consulta por clave.
- `TreeMap`: O(log n) para consulta e inserción.
- Cola: O(1) para encolar y desencolar.
- Lista enlazada: O(n) para buscar y agregar al final.
- Dijkstra con matriz: O(V²).
- Reserva/liberación horaria: O(duración).

## Consideraciones
La lógica de prerrequisitos verifica presencia en el historial y promedio acumulado del estudiante. Para una validación académica rigurosa, se debe asociar la calificación aprobatoria a cada código de materia. La aplicación es de memoria volátil; no hay almacenamiento persistente.
