import java.util.Scanner;
public class ConsoleIO {
    private final Scanner scanner = new Scanner(System.in);
    public void print(String text) { System.out.println(text); }
    public String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }
    public String readNonEmpty(String prompt) {
        String s = readLine(prompt);
        while (s.isEmpty()) {
            print("Input tidak boleh kosong.");
            s = readLine(prompt);
        }
        return s;
    }
    public int readInt(String prompt, int min, int max) {
        while (true) {
            try {
                int v = Integer.parseInt(readLine(prompt));
                if (v >= min && v <= max) return v;
                print("Masukkan angka " + min + " - " + max + ".");
            } catch (NumberFormatException e) {
                print("Input harus berupa angka.");
            }
        }
    }
}