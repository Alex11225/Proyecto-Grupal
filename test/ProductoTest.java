import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class ProductoTest {
    @Test
    public void ConstructorCorrecto() {
        Producto producto = new Producto("P123", "Ordenador", 20.0, 10);

        assertEquals("Ordenador", producto.getNombre());
        assertEquals(0, 0);
    }
}
