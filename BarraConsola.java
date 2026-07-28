import java.text.NumberFormat;
import java.util.Collection;
import java.util.Locale;

/**
 * Presenta la información con un diseño inspirado en una barra de café.
 */
public final class BarraConsola {
    private static final boolean COLOR = System.getenv("NO_COLOR") == null;
    private static final String RESET = COLOR ? "\u001B[0m" : "";
    private static final String CREMA = COLOR ? "\u001B[38;5;230m" : "";
    private static final String CAFE = COLOR ? "\u001B[38;5;130m" : "";
    private static final String VERDE = COLOR ? "\u001B[38;5;107m" : "";
    private static final String ROJO = COLOR ? "\u001B[38;5;167m" : "";
    private static final String CIAN = COLOR ? "\u001B[38;5;117m" : "";
    private static final NumberFormat MONEDA =
            NumberFormat.getCurrencyInstance(new Locale("es", "MX"));

    private BarraConsola() {
    }

    public static void mostrarPortada() {
        System.out.println(CAFE + "╭────────────────────────────────────────────────────────╮");
        System.out.println("│  ☕  CASA AROMA  /  INVENTARIO DE BARRA  /  EDICIÓN 10 │");
        System.out.println("│      Catálogo, comandas y reposición de insumos         │");
        System.out.println("╰────────────────────────────────────────────────────────╯" + RESET);
    }

    public static void mostrarResumen(AlmacenCafeteria almacen) {
        encabezado("RESUMEN DE LA BARRA");
        System.out.printf(CREMA
                        + "  VARIEDADES %02d  •  UNIDADES %02d  •  VALOR %s%n"
                        + RESET,
                almacen.contarProductos(), almacen.contarUnidades(),
                MONEDA.format(almacen.calcularValorTotal()));
    }

    public static void mostrarCarta(Collection<Producto> productos) {
        encabezado("CARTA DE PRODUCTOS");
        System.out.printf("%-11s %-10s %-23s %7s %12s%n",
                "CATEGORÍA", "CÓDIGO", "PRODUCTO", "STOCK", "PRECIO");
        for (Producto producto : productos) {
            String color = producto.necesitaReposicion() ? ROJO : VERDE;
            System.out.printf(color + "%-11s %-10s %-23s %7d %12s%n" + RESET,
                    producto.obtenerCategoria(), producto.getCodigo(),
                    recortar(producto.getNombre(), 23),
                    producto.getExistencias(),
                    MONEDA.format(producto.calcularPrecioVenta()));
            System.out.println(CREMA + "  ↳ "
                    + producto.describirProducto() + RESET);
        }
    }

    public static void mostrarComandas(String... movimientos) {
        encabezado("COMANDAS DEL TURNO");
        for (int i = 0; i < movimientos.length; i++) {
            System.out.printf(CIAN + "  #%02d  %s%n" + RESET,
                    i + 1, movimientos[i]);
        }
    }

    public static void mostrarReposicion(Collection<Producto> pendientes) {
        encabezado("BANDEJA DE REPOSICIÓN");
        if (pendientes.isEmpty()) {
            System.out.println("  No hay productos por reponer.");
            return;
        }
        for (Producto producto : pendientes) {
            System.out.printf(ROJO
                            + "  REPONER  %-23s  stock %d / mínimo %d%n"
                            + RESET,
                    producto.getNombre(), producto.getExistencias(),
                    producto.getMinimoRequerido());
        }
    }

    public static void mostrarConsulta(Producto producto) {
        encabezado("FICHA DEL PRODUCTO");
        System.out.printf("  %s  |  %s  |  %s%n",
                producto.getCodigo(), producto.obtenerCategoria(),
                producto.getNombre());
        System.out.println("  " + producto.describirProducto());
    }

    private static void encabezado(String texto) {
        System.out.println();
        System.out.println(CAFE + "── " + texto + " "
                + "─".repeat(Math.max(1, 52 - texto.length())) + RESET);
    }

    private static String recortar(String texto, int longitud) {
        return texto.length() <= longitud
                ? texto
                : texto.substring(0, longitud - 1) + "…";
    }
}
