import java.util.*;
import java.util.stream.*;

class Product {
    int id;
    String name;
    double price;

    Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    @Override
    public String toString() {
        return id + " " + name + " " + price;
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Product)) return false;

        Product p = (Product) obj;

        return name.equals(p.name) && price == p.price;
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, price);
    }
}
public class ProductStream {
     public static void main(String[] args) {

        List<Product> products = Arrays.asList(
            new Product(1, "Laptop", 55000),
            new Product(2, "Mobile", 15000),
            new Product(3, "Mouse", 500),
            new Product(4, "Keyboard", 1200),
            new Product(5, "Laptop", 55000),
            new Product(6, "Monitor", 8000),
            new Product(7, "Headphones", 900),
            new Product(8, "Tablet", 20000),
            new Product(9, "Keyboard", 1200)
        );

        System.out.println("Products with price >= 1000:");
        products.stream()
                .distinct()
                .filter(p->p.price>=1000)
                .sorted(Comparator.comparingDouble(p->p.price))
                .forEach(System.out::println);
    }
}
