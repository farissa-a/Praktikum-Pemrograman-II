public abstract class BasePage implements Page {
    private final String title;
    private final ConsoleIO io;
    protected BasePage(String title, ConsoleIO io) { this.title = title; this.io = io; }
    @Override public String getTitle() { return title; }
    protected ConsoleIO io() { return io; }
    @Override public final void run() {
        io.print("\n=== " + title + " ===");
        execute();
        io.print("======================");
    }
    protected abstract void execute();
}