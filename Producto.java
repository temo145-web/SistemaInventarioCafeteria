/**
 * Clase abstracta que concentra los datos y operaciones comunes del inventario.
 * No puede instanciarse directamente: se utiliza mediante sus clases derivadas.
 */
public abstract class Producto implements GestionStock {
    private final String codigo;
    private final String nombre;
    private final double costoBase;
    private int existencias;
    private final int minimoRequerido;

    protected Producto(String codigo, String nombre, double costoBase,
                       int existencias, int minimoRequerido) {
        if (codigo == null || codigo.isBlank()
                || nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException(
                    "El código y el nombre son obligatorios.");
        }
        if (costoBase <= 0 || existencias < 0 || minimoRequerido < 0) {
            throw new IllegalArgumentException(
                    "Los valores numéricos no son válidos.");
        }
        this.codigo = codigo;
        this.nombre = nombre;
        this.costoBase = costoBase;
        this.existencias = existencias;
        this.minimoRequerido = minimoRequerido;
    }

    /**
     * Método polimórfico: cada subclase aplica su propia fórmula de venta.
     */
    public abstract double calcularPrecioVenta();

    /**
     * Método polimórfico: devuelve información específica de cada producto.
     */
    public abstract String describirProducto();

    /**
     * Permite agrupar productos diferentes dentro del catálogo ordenado.
     */
    public abstract String obtenerCategoria();

    @Override
    public void agregarExistencias(int cantidad) {
        validarCantidad(cantidad);
        existencias += cantidad;
    }

    @Override
    public boolean retirarExistencias(int cantidad) {
        validarCantidad(cantidad);
        if (cantidad > existencias) {
            return false;
        }
        existencias -= cantidad;
        return true;
    }

    @Override
    public boolean necesitaReposicion() {
        return existencias <= minimoRequerido;
    }

    public double calcularValorEnInventario() {
        return calcularPrecioVenta() * existencias;
    }

    private void validarCantidad(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException(
                    "La cantidad debe ser mayor que cero.");
        }
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    protected double getCostoBase() {
        return costoBase;
    }

    public int getExistencias() {
        return existencias;
    }

    public int getMinimoRequerido() {
        return minimoRequerido;
    }
}
