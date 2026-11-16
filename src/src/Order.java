import java.util.*;
public class Order {
    private final String customer;
    private final Map<Product, Integer> items = new LinkedHashMap<>();
    public Order(String customer) { this.customer = customer; }
    public void addItem(Product p, int qty) { items.merge(p, qty, Integer::sum); }
    public String getCustomer() { return customer; }
    public Map<Product, Integer> getItems() { return Collections.unmodifiableMap(items); }
    public int getPrice() {
        int total = 0;
        for (Map.Entry<Product, Integer> e : items.entrySet())
            total += e.getKey().getPrice() * e.getValue();
        return total;
    }
}