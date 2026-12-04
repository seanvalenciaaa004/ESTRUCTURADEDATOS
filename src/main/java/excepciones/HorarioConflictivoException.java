package excepciones;
/** Excepcion de dominio para HorarioConflictivoException. */
public class HorarioConflictivoException extends Exception {
 private static final long serialVersionUID = 1L;
 public HorarioConflictivoException(String mensaje){super(mensaje);}
}
