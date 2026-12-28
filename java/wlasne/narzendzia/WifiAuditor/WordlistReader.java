
import java.io.*;
import java.util.*;

public class WordlistReader {

    public static List<String> read(String filename) {

        List<String> passwords = new ArrayList<>();

        try (BufferedReader reader =
             new BufferedReader(new FileReader(filename))) {

            String line;

            while ((line = reader.readLine()) != null) {
                if (!line.isBlank()) {
                    passwords.add(line.trim());
                }
            }

        } catch (IOException e) {
            System.out.println("Błąd odczytu pliku: " + e.getMessage());
        }

        return passwords;
    }
}
