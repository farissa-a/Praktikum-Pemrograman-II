import java.util.List;
public class MainMenu {
    private final List<Page> pages;
    private final ConsoleIO io;
    public MainMenu(List<Page> pages, ConsoleIO io) { this.pages = List.copyOf(pages); this.io = io; }
    public void show() {
        while (true) {
            io.print("\n===== KASIR KAFE =====");
            for (int i = 0; i < pages.size(); i++)
                io.print((i + 1) + ". " + pages.get(i).getTitle());
            io.print("0. Keluar");
            int choice = io.readInt("Pilih menu: ", 0, pages.size());
            if (choice == 0) { io.print("Terima kasih!"); return; }
            pages.get(choice - 1).run();
        }
    }
}