import java.util.List;
public class InputOrderPage extends BasePage {
    private final Catalog catalog;
    private final OrderStore store;
    public InputOrderPage(ConsoleIO io, Catalog catalog, OrderStore store) {
        super("Input Pesanan", io);
        this.catalog = catalog;
        this.store = store;
    }
    @Override protected void execute() {
        Order order = new Order(io().readNonEmpty("Nama pelanggan: "));
        List<Product> list = catalog.getAll();
        boolean more = true;
        while (more) {
            for (int i = 0; i < list.size(); i++) {
                Product p = list.get(i);
                io().print((i + 1) + ". " + p.getName() + " [" + p.getCategory() + "] Rp" + p.getPrice());
            }
            int no = io().readInt("Pilih produk (1-" + list.size() + "): ", 1, list.size());
            int qty = io().readInt("Jumlah (1-99): ", 1, 99);
            order.addItem(list.get(no - 1), qty);
            more = io().readInt("Tambah item lagi? (1=ya, 0=tidak): ", 0, 1) == 1;
        }
        store.add(order);
        io().print("Pesanan tersimpan. Total: Rp" + order.getPrice());
    }
}