/**
 * Interfaz que define las operaciones comunes para cualquier producto.
 * Las clases derivadas heredan su implementación desde la clase Producto.
 */
public interface GestionStock {
    void agregarExistencias(int cantidad);

    boolean retirarExistencias(int cantidad);

    boolean necesitaReposicion();
}
