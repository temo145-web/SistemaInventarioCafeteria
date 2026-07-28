import java.util.Comparator;
import java.util.NavigableSet;
import java.util.Optional;
import java.util.TreeSet;

/**
 * Administra el inventario mediante un TreeSet.
 * La colección mantiene un catálogo ordenado y evita códigos duplicados.
 */
public class AlmacenCafeteria {
    private static final Comparator<Producto> ORDEN_CATALOGO =
            Comparator.comparing(Producto::obtenerCategoria)
                    .thenComparing(Producto::getNombre)
                    .thenComparing(Producto::getCodigo);

    private final NavigableSet<Producto> productos =
            new TreeSet<>(ORDEN_CATALOGO);

    public boolean registrarProducto(Producto producto) {
        if (buscarPorCodigo(producto.getCodigo()).isPresent()) {
            return false;
        }
        return productos.add(producto);
    }

    public Optional<Producto> buscarPorCodigo(String codigo) {
        return productos.stream()
                .filter(producto ->
                        producto.getCodigo().equalsIgnoreCase(codigo))
                .findFirst();
    }

    public boolean registrarSalida(String codigo, int cantidad) {
        return buscarPorCodigo(codigo)
                .map(producto -> producto.retirarExistencias(cantidad))
                .orElse(false);
    }

    public void registrarEntrada(String codigo, int cantidad) {
        Producto producto = buscarPorCodigo(codigo)
                .orElseThrow(() ->
                        new IllegalArgumentException("Código no encontrado."));
        producto.agregarExistencias(cantidad);
    }

    public NavigableSet<Producto> obtenerCatalogo() {
        return new TreeSet<>(productos);
    }

    public NavigableSet<Producto> obtenerPendientesReposicion() {
        NavigableSet<Producto> pendientes = new TreeSet<>(ORDEN_CATALOGO);
        productos.stream()
                .filter(Producto::necesitaReposicion)
                .forEach(pendientes::add);
        return pendientes;
    }

    public int contarProductos() {
        return productos.size();
    }

    public int contarUnidades() {
        return productos.stream()
                .mapToInt(Producto::getExistencias)
                .sum();
    }

    public double calcularValorTotal() {
        return productos.stream()
                .mapToDouble(Producto::calcularValorEnInventario)
                .sum();
    }
}
