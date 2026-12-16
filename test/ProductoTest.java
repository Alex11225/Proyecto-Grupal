import static org.junit.Assert.assertEquals;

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
}
