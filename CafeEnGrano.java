/**
 * Clase derivada que representa café de especialidad empacado.
 */
public class CafeEnGrano extends Producto {
    private final String origen;
    private final String nivelTueste;
    private final int alturaCultivo;
    private final boolean organico;

    public CafeEnGrano(String codigo, String nombre, double costoBase,
                       int existencias, int minimoRequerido, String origen,
                       String nivelTueste, int alturaCultivo, boolean organico) {
        super(codigo, nombre, costoBase, existencias, minimoRequerido);
        this.origen = origen;
        this.nivelTueste = nivelTueste;
        this.alturaCultivo = alturaCultivo;
        this.organico = organico;
    }

    @Override
    public double calcularPrecioVenta() {
        double cargoOrganico = organico ? 38.0 : 0.0;
        return getCostoBase() * 1.45 + alturaCultivo * 0.02 + cargoOrganico;
    }

    @Override
    public String describirProducto() {
        return origen + ", tueste " + nivelTueste + ", "
                + alturaCultivo + " msnm"
                + (organico ? ", orgánico" : "");
    }

    @Override
    public String obtenerCategoria() {
        return "Café";
    }
}
