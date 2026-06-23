package pe.tecsup.carrito;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("CartService - reglas de negocio del carrito")
class CartServiceTest {

    private CartService cart;

    @BeforeEach
    void setUp() {
        cart = new CartService();
    }

    @Test
    @DisplayName("Carrito vacío: total debe ser 0.0")
    void getTotal_carritoVacio_retornaCero() {
        double total = cart.getTotal();
        assertEquals(0.0, total);
    }

    @Test
    @DisplayName("Agregar producto: total refleja el precio del producto")
    void addProduct_unProducto_totalIgualAlPrecio() {
        Product laptop = new Product("Laptop", 850.0);
        cart.addProduct(laptop);
        assertEquals(850.0, cart.getTotal());
    }

    @Test
    @DisplayName("Agregar mismo producto dos veces: total duplica su contribución")
    void addProduct_mismoProductoDosVeces_totalDuplicado() {
        Product libro = new Product("Libro", 50.0);
        cart.addProduct(libro);
        cart.addProduct(libro);
        assertEquals(100.0, cart.getTotal());
    }

    @Test
    @DisplayName("Producto con precio negativo: debe lanzar IllegalArgumentException")
    void addProduct_precioNegativo_lanzaExcepcion() {
        assertThrows(IllegalArgumentException.class,
            () -> cart.addProduct(new Product("Fraude", -10.0)));
    }

    @Test
    @DisplayName("Producto nulo: debe lanzar NullPointerException")
    void addProduct_productoNulo_lanzaExcepcion() {
        assertThrows(NullPointerException.class,
            () -> cart.addProduct(null));
    }

    @Test
    @DisplayName("Total mayor a 100: aplica descuento del 10%")
    void getTotalWithDiscount_totalMayorACien_aplicaDescuento() {
        cart.addProduct(new Product("TV", 120.0));
        assertEquals(108.0, cart.getTotalWithDiscount());
    }

    @Test
    @DisplayName("Total igual a 100: NO aplica descuento")
    void getTotalWithDiscount_totalExactamenteCien_sinDescuento() {
        cart.addProduct(new Product("Audífonos", 100.0));
        assertEquals(100.0, cart.getTotalWithDiscount());
    }

    @Test
    @DisplayName("Eliminar producto existente: total se reduce correctamente")
    void removeProduct_productoExistente_totalSeReduce() {
        Product libro = new Product("Libro", 40.0);
        cart.addProduct(libro);
        cart.addProduct(new Product("Cuaderno", 15.0));
        cart.removeProduct(libro);
        assertEquals(15.0, cart.getTotal());
    }

    @Test
    @DisplayName("Eliminar producto inexistente: no lanza excepción")
    void removeProduct_productoNoExiste_sinExcepcion() {
        Product fantasma = new Product("Fantasma", 99.0);
        assertDoesNotThrow(() -> cart.removeProduct(fantasma));
    }
}