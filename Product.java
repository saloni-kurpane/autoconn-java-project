import java.math.BigDecimal;

public record Product(
    String id,
    String name,
    BigDecimal price,
    int stock
) {
    public Product {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("ID cannot be blank");
        }

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be blank");
        }

        if (price == null || price.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Invalid price");
        }

        if (stock < 0) {
            throw new IllegalArgumentException("Stock cannot be negative");
        }
    }

    public static void main(String[] args) {
        Product p1 = new Product(
            "P101",
            "Laptop",
            new BigDecimal("-500"),
            10
        );

        System.out.println("Product ID: " + p1.id());
        System.out.println("Product Name: " + p1.name());
        System.out.println("Product Price: " + p1.price());
        System.out.println("Product Stock: " + p1.stock());
    }
}