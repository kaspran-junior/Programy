
import java.util.*;

public class PasswordAnalyzer {

    public static void analyze() {

        List<String> passwords =
            WordlistReader.read("hasla.txt");

        Set<String> unique = new HashSet<>(passwords);

        System.out.println("\n=== ANALIZA BAZY ===");
        System.out.println("Wszystkie wpisy: " + passwords.size());
        System.out.println("Unikalne hasła: " + unique.size());
        System.out.println(
            "Duplikaty: " + (passwords.size() - unique.size())
        );

        int weak = 0;

        for (String password : unique) {
            if (password.length() < 12) {
                weak++;
            }
        }

        System.out.println("Hasła krótkie: " + weak);
    }

    public static String checkStrength(String password) {

        int score = 0;

        if (password.length() >= 12) score++;
        if (password.matches(".*[A-Z].*")) score++;
        if (password.matches(".*[a-z].*")) score++;
        if (password.matches(".*[0-9].*")) score++;
        if (password.matches(".*[^a-zA-Z0-9].*")) score++;

        if (score <= 2) return "SŁABE";
        if (score <= 4) return "ŚREDNIE";

        return "MOCNE";
    }
}
