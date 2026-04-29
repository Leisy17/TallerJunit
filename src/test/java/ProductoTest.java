import org.example.Producto;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ProductoTest {
    @Test
    void stockMayorACero() {
        Producto producto = new Producto("Banana", 700.00, 20);
        assertTrue(producto.estaDisponible());
    }
    @Test
    void stockIgualACero() {
        Producto producto = new Producto("Manzana", 1200.00, 0);
        assertFalse(producto.estaDisponible());
    }

    @Test
    void reducirStock() {
        Producto producto = new Producto("Banana", 700.00, 20);
        producto.reducirStock(5);
        assertEquals(15, producto.getStock());
    }

    @Test
    void reducirMasDelStock() {
        Producto producto = new Producto("Banana", 700.00, 20);
        assertThrows(IllegalArgumentException.class, () -> producto.reducirStock(25));
    }

    @Test
    void precioNegativo() {
        try {
            Producto producto = new Producto("Banana", -700.00, 20);
        } catch (IllegalArgumentException exception) {
            assertEquals("El precio no puede ser negativo", exception.getMessage());
        }
    }

    // Prueba propia
    @Test
    void stockNegativo() {
        try {
            Producto producto = new Producto("Banana", 700.00, -20);
        } catch (IllegalArgumentException exception) {
            assertEquals("El stock no puede ser negativo", exception.getMessage());
        }
    }
}
