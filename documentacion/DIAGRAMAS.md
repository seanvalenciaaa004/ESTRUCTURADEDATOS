# Diagramas UML (representación textual)

## Herencia
```text
             Persona (abstracta)
             - nombre
             - id
             - email
             + mostrarInformacion()
                  /       \
                 /         \
          Estudiante       Profesor
          - semestre       - departamento
          - notas[][]      + mostrarInformacion()
          - historial
          + promedio()
```

## Componentes
```text
SistemaAcademico
 |-- HashMap<String, Estudiante>
 |-- HashMap<String, Materia>
 |-- TreeMap<String, Aula>
 |-- Facultad[5]
 |-- Pila<Runnable> (acciones)
 '-- ServicioRutas

Estudiante -- Double[10][20]
Estudiante -- ListaEnlazada (historial)
Materia ---- ListaEnlazada (prerrequisitos)
Materia ---- Cola (espera)
Aula ------- boolean[7][24]
ServicioRutas -- int[N][N]
ProcesadorCSV -- Cola (batch)
NavegadorReportes -- Pila (atrás/adelante)
```

## Ruta más corta
```text
Origen -> inicializar distancias -> seleccionar menor no visitado
       -> relajar vecinos -> repetir -> reconstruir camino -> destino
```
