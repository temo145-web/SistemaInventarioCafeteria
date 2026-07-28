/**
 * Clase derivada para artículos reutilizables vendidos en la cafetería.
 */
public class TazaTermica extends Producto {
    private final int capacidadMl;
    private final boolean doblePared;
    private final boolean personalizada;

    public TazaTermica(String codigo, String nombre, double costoBase,
                       int existencias, int minimoRequerido, int capacidadMl,
                       boolean doblePared, boolean personalizada) {
        super(codigo, nombre, costoBase, existencias, minimoRequerido);
        this.capacidadMl = capacidadMl;
        this.doblePared = doblePared;
        this.personalizada = personalizada;
    }

    @Override
    public double calcularPrecioVenta() {
        double cargoAislamiento = doblePared ? 45.0 : 0.0;
        double cargoDiseno = personalizada ? 32.0 : 0.0;
        return getCostoBase() * 1.38 + capacidadMl * 0.08
                + cargoAislamiento + cargoDiseno;
    }

    @Override
    public String describirProducto() {
        return capacidadMl + " ml"
                + (doblePared ? ", acero de doble pared" : ", pared sencilla")
                + (personalizada ? ", diseño de la casa" : "");
    }

    @Override
    public String obtenerCategoria() {
        return "Taza";
    }
}
