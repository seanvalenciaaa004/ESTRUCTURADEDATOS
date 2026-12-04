package servicios;

/**
 * Comando reversible del sistema. Cada accion conoce como restaurar el estado
 * anterior y como volver a aplicar el cambio.
 */
public interface Accion {
    void deshacer();
    void rehacer();
    String descripcion();
}
