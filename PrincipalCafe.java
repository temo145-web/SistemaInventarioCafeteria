/**
 * Clase principal que demuestra el polimorfismo con productos de cafetería.
 */
public class PrincipalCafe {
    public static void main(String[] args) {
        AlmacenCafeteria almacen = new AlmacenCafeteria();

        // Una referencia Producto puede contener objetos de distintas subclases.
        Producto cafe = new CafeEnGrano(
                "CAF-CH170", "Café Chiapas reserva", 320, 9, 3,
                "Chiapas", "medio", 1700, true);
        Producto jarabe = new JarabeArtesanal(
                "JAR-VAI75", "Jarabe de vainilla", 145, 4, 2,
                "Vainilla de Papantla", 750, false);
        Producto taza = new TazaTermica(
                "TAZ-TER45", "Taza térmica Casa Aroma", 210, 5, 2,
                450, true, true);

        almacen.registrarProducto(cafe);
        almacen.registrarProducto(jarabe);
        almacen.registrarProducto(taza);

        BarraConsola.mostrarPortada();
        BarraConsola.mostrarResumen(almacen);
        BarraConsola.mostrarCarta(almacen.obtenerCatalogo());

        almacen.registrarSalida("CAF-CH170", 7);
        almacen.registrarEntrada("JAR-VAI75", 5);
        almacen.registrarSalida("TAZ-TER45", 4);

        BarraConsola.mostrarComandas(
                "Salida de 7 bolsas de café Chiapas",
                "Entrada de 5 jarabes de vainilla",
                "Salida de 4 tazas térmicas");
        BarraConsola.mostrarResumen(almacen);
        BarraConsola.mostrarCarta(almacen.obtenerCatalogo());
        BarraConsola.mostrarReposicion(
                almacen.obtenerPendientesReposicion());
        almacen.buscarPorCodigo("JAR-VAI75")
                .ifPresent(BarraConsola::mostrarConsulta);
    }
}
