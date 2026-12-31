
import java.io.*;

public class WifiScanner {

    public static void scanNetworks() {

        System.out.println("\n=== SKANOWANIE WIFI ===");

        try {
            Process process = new ProcessBuilder(
                "nmcli",
                "-f", "IN-USE,SSID,SECURITY,SIGNAL",
                "device", "wifi", "list"
            ).inheritIO().start();

            process.waitFor();

        } catch (Exception e) {
            System.out.println(
                "Nie udało się przeskanować sieci: " +
                e.getMessage()
            );
        }
    }
}
