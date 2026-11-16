import java.util.*;
public class OrderStore {
    private final List<Order> orders = new ArrayList<>();
    public void add(Order o) { orders.add(o); }
    public List<Order> getAll() { return Collections.unmodifiableList(orders); }
}