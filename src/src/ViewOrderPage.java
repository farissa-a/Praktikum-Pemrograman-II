import java.util.*;
public class ViewOrderPage extends BasePage {
    private final OrderStore store;
    public ViewOrderPage(ConsoleIO io, OrderStore store) {
        super("Lihat Pesanan", io);
        this.store = store;
    }
    @Override protected void execute() {
        List<Order> orders = store.getAll();
        if (orders.isEmpty()) { io().print("Belum ada pesanan."); return; }
        int no = 1;
        for (Order o : orders) {
            io().print("\nPesanan #" + no++ + " - " + o.getCustomer());
            for (Map.Entry<Product, Integer> e : o.getItems().entrySet())
                io().print("  " + e.getKey().getName() + " x" + e.getValue()
                        + " = Rp" + (e.getKey().getPrice() * e.getValue()));
            io().print("  Total: Rp" + o.getPrice());
        }
    }
}