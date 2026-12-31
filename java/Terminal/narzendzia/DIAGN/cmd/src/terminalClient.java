
import java.io.*;
import java.nio.charset.StandardCharsets;

public class terminalClient {

    private Process process;
    private BufferedWriter input;
    private BufferedReader output;
    private Thread readerThread;

    // Uruchomienie terminala
    public void connect() throws IOException {

        process = new ProcessBuilder("bash", "--noprofile", "--norc")
                .redirectErrorStream(true)
                .start();

        input = new BufferedWriter(
                new OutputStreamWriter(
                        process.getOutputStream(),
                        StandardCharsets.UTF_8
                )
        );

        output = new BufferedReader(
                new InputStreamReader(
                        process.getInputStream(),
                        StandardCharsets.UTF_8
                )
        );

        System.out.println("Połączono z Bash!");
    }

    // Wysyłanie polecenia
    public synchronized void send(String command) throws IOException {

        if (!isConnected()) {
            throw new IllegalStateException("Terminal nie jest połączony!");
        }

        input.write(command);
        input.newLine();
        input.flush();
    }

    // Wykonywanie pliku SH
    public void executeScript(String path) throws IOException {
        send("source " + quote(path));
    }

    // Odczytywanie odpowiedzi w osobnym wątku
    public void listen() {

        readerThread = new Thread(() -> {

            try {
                String line;

                while ((line = output.readLine()) != null) {
                    System.out.println("[TERMINAL] " + line);
                }

            } catch (IOException e) {
                System.out.println("Błąd odczytu: " + e.getMessage());
            }

        });

        readerThread.setDaemon(true);
        readerThread.start();
    }

    // Sprawdzenie połączenia
    public boolean isConnected() {
        return process != null && process.isAlive();
    }

    // Zmiana katalogu
    public void cd(String directory) throws IOException {
        send("cd -- " + quote(directory));
    }

    // Wyświetlenie katalogu
    public void pwd() throws IOException {
        send("pwd");
    }

    // Zakończenie terminala
    public void disconnect() {

        try {
            if (input != null) {
                send("exit");
            }
        } catch (Exception ignored) {
        }

        if (process != null && process.isAlive()) {
            process.destroy();
        }
    }

    // Bezpieczne cytowanie argumentu tekstowego dla Basha
    private String quote(String value) {
        return "'" + value.replace("'", "'\\''") + "'";
    }
}
