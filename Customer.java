public record Customer(
    String id,
    String name,
    String email
) {
    public Customer {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be blank");
        }

        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Email cannot be blank");
        }
    }

    public static void main(String[] args) {
        Customer c1 = new Customer(
            "101",
            "",
            "saloni@gmail.com"
        );

        System.out.println("Customer ID: " + c1.id());
        System.out.println("Customer Name: " + c1.name());
        System.out.println("Customer Email: " + c1.email());
    }
}