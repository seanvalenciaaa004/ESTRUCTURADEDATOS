package modelo;

import excepciones.HorarioConflictivoException;

/** Aula universitaria con una matriz nativa de disponibilidad semanal. */
public class Aula {
    private final String nombre;
    private final int capacidad;
    private final boolean[][] horario = new boolean[7][24];

    public Aula(String nombre, int capacidad) {
        if (nombre == null || nombre.isBlank() || capacidad < 1) {
            throw new IllegalArgumentException("Aula invalida");
        }
        this.nombre = nombre.trim();
        this.capacidad = capacidad;
    }

    public String getNombre() { return nombre; }
    public int getCapacidad() { return capacidad; }

    private void validarRango(int dia, int hora, int duracion) {
        if (dia < 0 || dia >= 7 || hora < 0 || duracion < 1 || hora + duracion > 24) {
            throw new IllegalArgumentException("Dia, hora o duracion fuera de rango");
        }
    }

    public boolean consultarDisponibilidad(int dia, int hora) {
        validarRango(dia, hora, 1);
        return !horario[dia][hora];
    }

    /** Reserva todas las horas o no modifica ninguna si existe conflicto. */
    public void reservar(int dia, int hora, int duracion) throws HorarioConflictivoException {
        validarRango(dia, hora, duracion);
        for (int h = hora; h < hora + duracion; h++) {
            if (horario[dia][h]) {
                throw new HorarioConflictivoException("Horario ocupado: dia " + dia + ", hora " + h);
            }
        }
        for (int h = hora; h < hora + duracion; h++) horario[dia][h] = true;
    }

    public void liberar(int dia, int hora, int duracion) {
        validarRango(dia, hora, duracion);
        for (int h = hora; h < hora + duracion; h++) horario[dia][h] = false;
    }

    /** Consulta el estado interno para construir una accion reversible. */
    public boolean estaReservado(int dia, int hora) {
        validarRango(dia, hora, 1);
        return horario[dia][hora];
    }

    /** Restaura una celda concreta al estado guardado por deshacer/rehacer. */
    public void establecerEstado(int dia, int hora, boolean reservado) {
        validarRango(dia, hora, 1);
        horario[dia][hora] = reservado;
    }
}
