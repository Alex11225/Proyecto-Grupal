import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class ProductoTest {
    @Test
    public void constructorCorrecto() {
        Producto producto = new Producto("P123", "Ordenador", 20.0, 10);

        assertEquals("Ordenador", producto.getNombre());
        assertEquals(20.0, producto.getPrecio(), 0.001);
        assertEquals(10, producto.getStock());

    }

    @Test
    public void constructorPrecioNegativo() {
        Producto producto = new Producto("P123", "Ordenador", -20.0, 10);

        assertEquals(0, producto.getPrecio(), 0.001);
    }

    @Test
    public void constructorStockNegativo() {
        Producto producto = new Producto("P123", "Ordenador", 20.0, -10);

        assertEquals(0, producto.getStock());
    }

    @Test
    public void constructorNombreVacio() {
        Producto producto = new Producto("P123", "", 20.0, -10);

        assertEquals("Sin nombre", producto.getNombre());
    }

    @Test
    public void vender() {
        Producto producto = new Producto("P123", "Teclado", 20.0, 10);

        assertTrue(producto.vender(9));
        assertFalse(producto.vender(20));
        assertFalse(producto.vender(-1));
        assertFalse(producto.vender(0));
    }

    @Test
    public void reponer() {
        Producto producto = new Producto("P123", "Teclado", 20.0, 0);
        assertTrue(producto.reponer(1));
        assertFalse(producto.reponer(0));
        assertFalse(producto.reponer(-1));
    }

    @Test
    public void venderTodoElStock() {
        Producto producto = new Producto("P123", "Teclado", 20.0, 10);

        assertTrue(producto.vender(10));
        assertEquals(0, producto.getStock());
    }

    @Test
    public void venderSinExitoNoCambiaElStock() {
        Producto producto = new Producto("P123", "Teclado", 20.0, 10);

        assertFalse(producto.vender(11));
        assertEquals(10, producto.getStock());

        assertFalse(producto.vender(0));
        assertEquals(10, producto.getStock());

        assertFalse(producto.vender(-1));
        assertEquals(10, producto.getStock());
    }

    @Test
    public void reponerSinExitoNoCambiaElStock() {
        Producto producto = new Producto("P123", "Teclado", 20.0, 10);

        assertFalse(producto.reponer(0));
        assertEquals(10, producto.getStock());

        assertFalse(producto.reponer(-1));
        assertEquals(10, producto.getStock());
    }

    @Test
    public void setPrecioValido() {
        Producto producto = new Producto("P123", "Teclado", 20.0, 10);

        assertTrue(producto.setPrecio(25.0));
        assertEquals(25.0, producto.getPrecio(), 0.001);
    }

    @Test
    public void setPrecioCero() {
        Producto producto = new Producto("P123", "Teclado", 20.0, 10);

        assertTrue(producto.setPrecio(0.0));
        assertEquals(0.0, producto.getPrecio(), 0.001);
    }

    @Test
    public void setPrecioNegativoFallaSinCambiarPrecio() {
        Producto producto = new Producto("P123", "Teclado", 20.0, 10);

        assertFalse(producto.setPrecio(-5.0));
        assertEquals(20.0, producto.getPrecio(), 0.001);
    }

    @Test
    public void aplicarDescuentoDelVeinticincoPorCiento() {
        Producto producto = new Producto("P123", "Teclado", 20.0, 10);

        assertTrue(producto.aplicarDescuento(25.0));
        assertEquals(15.0, producto.getPrecio(), 0.001);
    }

    @Test
    public void aplicarDescuentoDelCeroPorCiento() {
        Producto producto = new Producto("P123", "Teclado", 20.0, 10);

        assertTrue(producto.aplicarDescuento(0.0));
        assertEquals(20.0, producto.getPrecio(), 0.001);
    }

    @Test
    public void aplicarDescuentoDelCienPorCiento() {
        Producto producto = new Producto("P123", "Teclado", 20.0, 10);

        assertTrue(producto.aplicarDescuento(100.0));
        assertEquals(0.0, producto.getPrecio(), 0.001);
    }

    @Test
    public void descuentoFueraDeRangoFallaSinCambiarPrecio() {
        Producto producto = new Producto("P123", "Teclado", 20.0, 10);

        assertFalse(producto.aplicarDescuento(101.0));
        assertEquals(20.0, producto.getPrecio(), 0.001);

        assertFalse(producto.aplicarDescuento(-1.0));
        assertEquals(20.0, producto.getPrecio(), 0.001);
    }

    @Test
    public void hayStockConCeroUnidades() {
        Producto producto = new Producto("P123", "Teclado", 20.0, 0);

        assertFalse(producto.hayStock());
    }

    @Test
    public void hayStockConUnaUnidad() {
        Producto producto = new Producto("P123", "Teclado", 20.0, 1);

        assertTrue(producto.hayStock());
    }

    @Test
    public void calcularValorDelStock() {
        Producto producto = new Producto("P123", "Teclado", 20.0, 3);

        assertEquals(60.0, producto.calcularValorStock(), 0.001);
    }
}
