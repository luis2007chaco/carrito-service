package pe.tecsup.carrito;

import java.util.ArrayList;
import java.util.List;

public class CartService {

    private static final double DISCOUNT_RATE = 0.10;
    private static final double DISCOUNT_THRESHOLD = 100.0;

    private List<Product> products = new ArrayList<>();

    public double getTotal() {
        return products.stream()
                .mapToDouble(Product::getPrice)
                .sum();
    }

    public void addProduct(Product product) {
        if (product == null) {
            throw new NullPointerException("No se puede agregar un producto nulo");
        }
        if (product.getPrice() < 0) {
            throw new IllegalArgumentException(
                "El precio del producto no puede ser negativo: " + product.getPrice());
        }
        products.add(product);
    }

    public void removeProduct(Product product) {
        products.remove(product);
    }

    public double getTotalWithDiscount() {
        double total = getTotal();
        if (total > DISCOUNT_THRESHOLD) {
            return total * (1 - DISCOUNT_RATE);
        }
        return total;
    }
}