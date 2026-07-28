/**
 * Clase derivada que modela jarabes utilizados en bebidas de cafetería.
 */
public class JarabeArtesanal extends Producto {
    private final String sabor;
    private final int mililitros;
    private final boolean sinAzucar;

    public JarabeArtesanal(String codigo, String nombre, double costoBase,
                          int existencias, int minimoRequerido, String sabor,
                          int mililitros, boolean sinAzucar) {
        super(codigo, nombre, costoBase, existencias, minimoRequerido);
        this.sabor = sabor;
        this.mililitros = mililitros;
        this.sinAzucar = sinAzucar;
    }

    @Override
    public double calcularPrecioVenta() {
        double cargoFormula = sinAzucar ? 28.0 : 0.0;
        return getCostoBase() * 1.55 + mililitros * 0.035 + cargoFormula;
    }

    @Override
    public String describirProducto() {
        return sabor + ", botella de " + mililitros + " ml"
                + (sinAzucar ? ", sin azúcar" : ", receta clásica");
    }

    @Override
    public String obtenerCategoria() {
        return "Jarabe";
    }
}
