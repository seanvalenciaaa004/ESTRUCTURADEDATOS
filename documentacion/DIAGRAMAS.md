# Diagramas del sistema

El diagrama UML editable de clases está en `DIAGRAMA_CLASES.puml`. Puede abrirse con PlantUML o cualquier extensión compatible.

## Herencia
```text
Persona (abstracta)
├── Estudiante
│   ├── Double[10][20] notas
│   └── ListaEnlazada historial
└── Profesor
    ├── departamento
    └── salario
```

## Componentes y estructuras
```text
SistemaAcademico
 ├── HashMap<String, Estudiante>
 ├── HashMap<String, Materia>
 ├── TreeMap<String, Aula>
 ├── Facultad[5]
 ├── Pila<Accion> pilaDeshacer / pilaRehacer
 └── ServicioRutas
      └── int[N][N] distancias

Estudiante ── Double[10][20] notas
Estudiante ── ListaEnlazada historial
Materia ───── ListaEnlazada prerrequisitos
Materia ───── Cola FIFO espera
Aula ──────── boolean[7][24]
ProcesadorCSV ─ Cola FIFO batch
NavegadorReportes ─ Pila LIFO atrás/adelante
```

## Flujo de inscripción
```text
Buscar estudiante y materia
       ↓
Validar cada prerrequisito con su nota individual (>= 3.0)
       ↓
¿Hay cupo? ── No ──> Encolar en espera FIFO
       │
      Sí
       ↓
Inscribir y guardar Acción reversible
```

## Dijkstra
```text
Origen → distancias iniciales → vértice no visitado más cercano
       → relajar aristas → repetir → reconstruir predecesores → destino
```
