
import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("\033[36m");
        System.out.println("================================");
        System.out.println("       JAVA WIFI AUDITOR");
        System.out.println("================================");
        System.out.println("\033[0m");

        while (true) {
            System.out.println("\n[1] Skanuj sieci WiFi");
            System.out.println("[2] Analizuj bazę haseł");
            System.out.println("[3] Sprawdź siłę hasła");
            System.out.println("[4] Generuj raport");
            System.out.println("[0] Wyjście");

            System.out.print("\nWybierz: ");

            String choice = input.nextLine();

            switch (choice) {
                case "1":
                    WifiScanner.scanNetworks();
                    break;

                case "2":
                    PasswordAnalyzer.analyze();
                    break;

                case "3":
                    System.out.print("Podaj hasło: ");
                    String password = input.nextLine();

                    System.out.println(
                        "Ocena: " +
                        PasswordAnalyzer.checkStrength(password)
                    );
                    break;

                case "4":
                    SecurityReport.generate();
                    break;

                case "0":
                    System.out.println("Koniec programu.");
                    return;

                default:
                    System.out.println("Nieprawidłowa opcja.");
            }
        }
    }
}
