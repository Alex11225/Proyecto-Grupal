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

        assertTrue(producto.vender(1));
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
}

    @Test
    public void vender() {
        Producto producto = new Producto("P123", "Teclado", 20.0, 10);

        assertTrue(producto.vender(1));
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
