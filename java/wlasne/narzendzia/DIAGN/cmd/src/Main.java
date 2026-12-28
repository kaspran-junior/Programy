import jdk.swing.interop.SwingInterOpUtils;

import java.awt.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Main {
    public class Colors {

        public static final String RESET = "\033[0m";

        public static final String RED = "\033[31m";
        public static final String GREEN = "\033[32m";
        public static final String YELLOW = "\033[33m";
        public static final String BLUE = "\033[34m";
        public static final String PURPLE = "\033[35m";
        public static final String CYAN = "\033[36m";
        public static final String WHITE = "\033[37m";

        public static final String BOLD = "\033[1m";
        public static final String UNDERLINE = "\033[4m";
        public static final String ITALIC = "\033[3m";
        public static final String STRIKETHROUGH = "\033[9m";


        public static String RED(String st) {
            return RED + st + RESET;
        }

        public static String GREEN(String st) {
            return GREEN + st + RESET;
        }

        public static String YELLOW(String st) {
            return YELLOW + st + RESET;
        }

        public static String BLUE(String st) {
            return BLUE + st + RESET;
        }

        public static String PURPLE(String st) {
            return PURPLE + st + RESET;
        }

        public static String CYAN(String st) {
            return CYAN + st + RESET;
        }

        public static String WHITE(String st) {
            return WHITE + st + RESET;
        }

        public static String BOLD(String st) {
            return BOLD + st + RESET;
        }

        public static String UNDERLINE(String st) {
            return UNDERLINE + st + RESET;
        }

        public static String ITALIC(String st) {
            return ITALIC + st + RESET;
        }

        public static String STRIKETHROUGH(String st) {
            return STRIKETHROUGH + st + RESET;
        }

        public static String BOLD_RED(String st) {
            return BOLD + RED + st + RESET;
        }

        public static String BOLD_GREEN(String st) {
            return BOLD + GREEN + st + RESET;
        }

        public static String BOLD_YELLOW(String st) {
            return BOLD + YELLOW + st + RESET;
        }
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        while(true) {
            System.out.println(Colors.GREEN + "==========DIAGNOSTIC CENTRUM OF LINUX KERNEL==========" + Colors.RESET);

            System.out.println("0 => bash terminal");
            System.out.println("1 => One prompt");
            System.out.println("2 => Execute script");
            System.out.println("3 => Diagnostic menu");
            System.out.println("4 => Logs");

            System.out.println("Enter option: ");
            terminalClient cmd = new terminalClient();
            try {
                int w = sc.nextInt();
                if (w >= 4 || w <= -1) {
                    System.out.println(Colors.RED("Enter correct option"));
                    continue;
                }
                switch (w){
                    case 0:
                        bash(sc,cmd);
                        continue;
                    case 1:
                        prompt(sc,cmd);
                        continue;
                }
            } catch (Exception e) {
                System.out.println(Colors.RED("Enter correct option"));
                continue;
            }
        }
    }


    public static void bash(Scanner sc, terminalClient cmd) {
        // Czyszczenie terminala
        System.out.print("\033[H\033[2J");
        System.out.flush();

        System.out.println(Colors.BLUE + "=========== BASH =============" + Colors.RESET);

        System.out.println("Connecting...\n");

        try {
            cmd.connect();

            if (!cmd.isConnected()) {
                System.out.println(Colors.RED("Connection error!"));
                return;
            }

            System.out.println(Colors.BOLD_GREEN("Connected successfully!"));
            System.out.println(Colors.BOLD("To exit write '!#@@!*'"));

            while (cmd.isConnected()) {
                System.out.print(Colors.CYAN("[BASH]:> "));

                String input = sc.nextLine().trim();

                if (input.equals("!#@@!*")) {
                    System.out.println(Colors.YELLOW("Disconnecting..."));
                    sc.nextLine();
                    return;
                }

                if (input.isEmpty()) {
                    continue;
                }

                try {
                    cmd.send(input);
                    cmd.listen();
                } catch (IOException e) {
                    System.out.println(Colors.RED("Communication error: " + e.getMessage()));
                    break;
                }
            }

        } catch (Exception e) {
            System.out.println(Colors.RED("Connection error: " + e.getMessage()));
        }

        System.out.println(Colors.YELLOW("BASH disconnected."));
    }
    public static void prompt(Scanner sc, terminalClient cmd){
        System.out.print("\033[H\033[2J");
        System.out.println("Conecting ...");
        cmd.connect();
        if(!cmd.isConnected()){
            System.out.println(Colors.RED("Conecting error"));
            return;
        }
        System.out.println(Colors.GREEN("Enter prompt ::>"));
        try {
            cmd.send(sc.nextLine());
            Thread.sleep(5000);
        } catch (Exception e) {
            System.out.println(Colors.RED("Sending error " + e.getMessage()));
        }
    }

    public static class terminalClient {

        private Process process;
        private BufferedWriter input;
        private BufferedReader output;
        private Thread readerThread;

        // Uruchomienie terminala
        public void connect(){
            try {
                process = new ProcessBuilder("bash", "--noprofile", "--norc")
                        .redirectErrorStream(true)
                        .start();
            } catch (IOException e) {
                System.out.println(Colors.RED("Conecting error"));
            }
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

            System.out.println(Colors.BOLD_GREEN("Conected with bash sukcesfuly!"));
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
                        System.out.println(" " + line);
                    }

                } catch (IOException e) {
                    System.out.println(Colors.RED("Conected with bash sukcesfuly!"));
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

}
