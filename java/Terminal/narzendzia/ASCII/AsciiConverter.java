
import java.util.Scanner;

public class AsciiConverter {

    static final String RESET = "\033[0m";
    static final String RED = "\033[31m";
    static final String GREEN = "\033[32m";
    static final String YELLOW = "\033[33m";
    static final String BLUE = "\033[34m";
    static final String PURPLE = "\033[35m";
    static final String CYAN = "\033[36m";
    static final String BOLD = "\033[1m";

    static Scanner scanner = new Scanner(System.in);

    static void banner() {
        System.out.println(CYAN + BOLD);
        System.out.println("╔══════════════════════════════════╗");
        System.out.println("║       ⚡ ASCII CONVERTER ⚡       ║");
        System.out.println("║          TERMINAL v1.0           ║");
        System.out.println("╚══════════════════════════════════╝");
        System.out.println(RESET);
    }

    static void menu() {
        System.out.println(GREEN + "  📝 1. Text -> ASCII");
        System.out.println("  🔢 2. ASCII -> Text");
        System.out.println("  📋 3. ASCII Table");
        System.out.println("  🧹 4. Clear screen");
        System.out.println(RED + "  🚪 0. Exit" + RESET);
        System.out.print(YELLOW + "\n  ➜ Select option: " + RESET);
    }

    static void toAscii() {
        System.out.print(CYAN + "\n  Enter text: " + RESET);
        String text = scanner.nextLine();

        System.out.println(GREEN + "\n  RESULT:");
        text.codePoints().forEach(cp ->
            System.out.print(cp + " ")
        );
        System.out.println(RESET);
    }

    static void toText() {
        System.out.print(CYAN + "\n  Enter ASCII codes: " + RESET);
        String input = scanner.nextLine();

        try {
            StringBuilder result = new StringBuilder();

            for (String code : input.trim().split("\\s+")) {
                int value = Integer.parseInt(code);

                if (value < 0 || value > 127) {
                    throw new IllegalArgumentException();
                }

                result.append((char) value);
            }

            System.out.println(GREEN + "\n  RESULT: " +
                    YELLOW + result + RESET);

        } catch (Exception e) {
            System.out.println(RED +
                    "  ✖ Invalid ASCII codes!" + RESET);
        }
    }

    static void asciiTable() {
        System.out.println(PURPLE + "\n  ASCII TABLE");
        System.out.println("------------------------------");

        for (int i = 32; i <= 126; i++) {
            System.out.printf(
                GREEN + "  %3d" + RESET +
                "  ->  " + YELLOW + "%c\n" + RESET,
                i, (char) i
            );
        }
    }

    static void clear() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    public static void main(String[] args) {

        while (true) {
            banner();
            menu();

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    toAscii();
                    break;

                case "2":
                    toText();
                    break;

                case "3":
                    asciiTable();
                    break;

                case "4":
                    clear();
                    break;

                case "0":
                    System.out.println(
                        GREEN + "\n  👋 Goodbye!\n" + RESET
                    );
                    return;

                default:
                    System.out.println(
                        RED + "\n  ✖ Invalid option!" + RESET
                    );
            }

            System.out.println(
                YELLOW + "\n  Press ENTER to continue..." + RESET
            );
            scanner.nextLine();
            clear();
        }
    }
}
