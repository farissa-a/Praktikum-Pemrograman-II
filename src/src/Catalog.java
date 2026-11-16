import java.util.*;
public class Catalog {
    private final List<Product> products = new ArrayList<>();
    public Catalog() {
        products.add(new Product("Nasi Goreng", 20000, "Makanan"));
        products.add(new Product("Roti Bakar", 12000, "Makanan"));
        products.add(new Product("Kentang Goreng", 15000, "Makanan"));
        products.add(new Product("Kopi Susu", 18000, "Minuman Regular"));
        products.add(new Product("Teh Tarik", 14000, "Minuman Regular"));
        products.add(new Product("Es Jeruk", 10000, "Minuman Large"));
    }
    public List<Product> getAll() { return Collections.unmodifiableList(products); }
}