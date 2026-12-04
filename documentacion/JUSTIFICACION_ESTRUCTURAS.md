# Justificación de estructuras de datos

Este documento explica la elección y el uso de cada estructura solicitada en el proyecto de Planificación Académica. Las matrices y arreglos obligatorios son arreglos nativos de Java; no se sustituyen por colecciones.

| Estructura exigida | Clase / atributo | Justificación |
|---|---|---|
| `boolean[7][24]` | `modelo.Aula.horario` | Acceso directo O(1) para consultar si un día y hora están ocupados. La reserva valida primero todas las celdas y evita reservas parciales. |
| `int[N][N]` | `servicios.ServicioRutas.distancias` | Matriz de adyacencia del grafo no dirigido del campus. Dijkstra calcula rutas de costo mínimo. |
| `Double[10][20]` | `modelo.Estudiante.notas` | Conserva diez semestres y hasta veinte notas por semestre. `null` representa una nota aún no registrada. |
| `Facultad[5]` | `servicios.SistemaAcademico.facultades` | Arreglo de capacidad fija, con validación de índices de 0 a 4. |
| Lista enlazada | `estructuras.ListaEnlazada` | Implementación propia con nodos; se usa en prerrequisitos e historial de materias cursadas. |
| Cola FIFO | `estructuras.Cola` | Implementación propia con nodos y punteros a frente/final; sirve para la espera y para las solicitudes CSV. |
| Pila LIFO | `estructuras.Pila` | Se utiliza para las dos pilas de acciones deshacer/rehacer y para atrás/adelante del navegador de reportes. |
| HashMap | `SistemaAcademico.estudiantes` | Índice de estudiantes por ID, con búsqueda promedio O(1). |
| TreeMap | `SistemaAcademico.aulas` | Mantiene las aulas ordenadas por nombre y ofrece búsqueda/inserción O(log n). |

## Decisiones de diseño

- Se implementaron manualmente lista enlazada y cola para evidenciar nodos, enlaces y operaciones FIFO.
- La pila utiliza `ArrayDeque` de Java, una implementación eficiente de LIFO; se evita la clase heredada `Stack`.
- Se conserva una matriz auxiliar de códigos junto al arreglo de notas para asociar cada calificación con su materia.
- Las operaciones reversibles se representan con `Accion`, que define explícitamente `deshacer` y `rehacer`. Esto evita reutilizar incorrectamente una misma función inversa para ambas direcciones.
- Los datos se guardan en memoria durante la ejecución. El CSV es una entrada por lotes, no un mecanismo de persistencia de todo el sistema.

## Complejidad aproximada

- HashMap: O(1) promedio para búsqueda por ID.
- TreeMap: O(log n) para búsqueda e inserción.
- Lista enlazada: O(n) para búsqueda y eliminación; agregar al final O(1).
- Cola: O(1) para encolar y desencolar.
- Pila: O(1) para apilar y desapilar.
- Consulta de una hora: O(1); reserva/liberación: O(duración).
- Dijkstra con matriz de adyacencia: O(V²) tiempo y O(V) memoria auxiliar.

## Reglas académicas

Un prerrequisito se considera aprobado si el estudiante tiene una nota registrada para su código y esa nota es al menos 3.0. Se rechazan ciclos de prerrequisitos. Las notas admiten valores entre 0.0 y 5.0.
