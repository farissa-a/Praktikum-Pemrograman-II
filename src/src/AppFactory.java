import java.util.List;
public class AppFactory {
    public static MainMenu createMenu() {
        ConsoleIO io = new ConsoleIO();
        Catalog catalog = new Catalog();
        OrderStore store = new OrderStore();
        List<Page> pages = List.of(
                new InputOrderPage(io, catalog, store),
                new ViewOrderPage(io, store));
        return new MainMenu(pages, io);
    }
}