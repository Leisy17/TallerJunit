import org.example.Carrito;
import org.example.Producto;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CarritoTest {
    @Test
    void carritoVacio() {
        Carrito carrito = new Carrito();
        assertTrue(carrito.estaVacio());
    }
    @Test
    void agregarProducto() {
        Carrito carrito = new Carrito();
        carrito.agregar(new Producto("Banana", 700.00, 20));
        assertEquals(1, carrito.cantidadDeProductos());
    }
    @Test
    void totalCarrito() {
        Carrito carrito = new Carrito();
        carrito.agregar(new Producto("Banana", 700.00, 20));
        carrito.agregar(new Producto("Manzana", 1200.00, 10));
        assertEquals(1900.00, carrito.calcularTotal());
    }
    @Test
    void carritoNoVacio() {
        Carrito carrito = new Carrito();
        carrito.agregar(new Producto("Banana", 700.00, 20));
        assertNotEquals(0, carrito.cantidadDeProductos());
    }
    @Test
    void carritoTotalVacio() {
        Carrito carrito = new Carrito();
        assertEquals(0, carrito.calcularTotal());
    }
    // Como se usa arrayList y no HashSet con un id unico para cada producto, queda expuesto a duplicados (clase de ayer)
    @Test
    void agregarProductosDuplicados() {
        Carrito carrito = new Carrito();
        Producto banana = new Producto("Banana", 700.00, 20);
        carrito.agregar(banana);
        carrito.agregar(banana);
        assertEquals(2, carrito.cantidadDeProductos());
        assertEquals(1400.00, carrito.calcularTotal());
    }
}
