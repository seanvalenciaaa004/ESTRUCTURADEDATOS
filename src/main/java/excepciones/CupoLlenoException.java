package excepciones;
/** Excepcion de dominio para CupoLlenoException. */
public class CupoLlenoException extends Exception {
 private static final long serialVersionUID = 1L;
 public CupoLlenoException(String mensaje){super(mensaje);}
}
