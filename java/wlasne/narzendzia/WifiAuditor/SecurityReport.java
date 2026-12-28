
import java.io.*;
import java.time.*;

public class SecurityReport {

    public static void generate() {

        try (PrintWriter writer =
             new PrintWriter(new FileWriter("wynik.txt"))) {

            writer.println("WIFI SECURITY REPORT");
            writer.println("====================");
            writer.println("Data: " + LocalDateTime.now());

            writer.println(
                "Liczba haseł: " +
                WordlistReader.read("hasla.txt").size()
            );

            writer.println("Analiza zakończona.");

            System.out.println("Raport zapisany: wynik.txt");

        } catch (IOException e) {
            System.out.println("Błąd raportu: " + e.getMessage());
        }
    }
}
