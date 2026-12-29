import java.awt.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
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

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            wyczyscEkran();
            System.out.flush();
            System.out.println(Colors.BLUE("============ GRA TYSIĄC ================"));
            System.out.println(Colors.GREEN("1. Nowa gra"
                    + "\n2. Kontynuuj grę"
                    + "\n3. Archiwum"
                    + "\n4. Ustawienia"
                    + "\n0. Wyjście"
                    + "\n\nPodaj opcję:"));

            String a = sc.nextLine().trim();

            switch (a) {
                case "1" -> nowaGra(sc);
                case "2" -> kntGra();
                case "3" -> archiwum();
                case "4" -> ustawienia();
                case "0" -> {
                    System.out.println(Colors.BLUE("Do zobaczenia!"));
                    return;
                }
                default -> {
                    System.out.println(Colors.RED("Zła opcja! Wciśnij Enter, aby spróbować ponownie."));
                    sc.nextLine();
                }
            }
        }
    }
    public static void wyczyscEkran() {
        System.out.print("\033[H\033[2J\033[3J");
        System.out.flush();
    }


    public static void nowaGra(Scanner sc) {
        wyczyscEkran();
        ArrayList<String> gracze = new ArrayList<>();
        ArrayList<Integer> pkt = new ArrayList<>(List.of());
        wyczyscEkran();
        System.out.flush();
        System.out.println(Colors.BLUE("============= NOWA GRA =============="));

        int g;
        while (true) {
            System.out.println(Colors.BOLD("Podaj ilość graczy (2 - 4):"));
            if (sc.hasNextInt()) {
                g = sc.nextInt();
                sc.nextLine(); // czyści Enter po liczbie
                if (g >= 2 && g <= 4) {
                    break;
                }
                System.out.println(Colors.RED("Liczba graczy musi być od 2 do 4."));
            } else {
                sc.nextLine(); // usuwa błędny wpis (np. "d") z bufora
                System.out.println(Colors.RED("Podaj poprawną opcję."));
            }
        }

        for (int i = 1; i <= g; i++) {
            while (true) {
                printInitiatePlayer(i);
                String imie = sc.nextLine().trim();
                if (!imie.isBlank()) {
                    pkt.add(0);
                    gracze.add(imie);
                    break;
                }
                System.out.println(Colors.RED("Imię nie może być puste."));
            }
        }

        System.out.println(Colors.GREEN("Czy rozpocząć grę? (y/n):"));
        String decyzja = sc.nextLine().trim();
        if (!decyzja.equalsIgnoreCase("y")) {
            return;
        }

        if(g == 3){
            while(true){
                System.out.println("Rozdanie      "+gracze.getFirst()+"            "+gracze.get(1)+"          "+gracze.getLast());
                System.out.println("0.            |    "+pkt.getFirst()+
                        "    |      |    "+pkt.get(1)+"    |      |     "+pkt.getLast()+"    |");
                sc.nextLine();
                //Będzie kontynuowany

            }
        }
    }

    public static void printInitiatePlayer(int s) {
        System.out.println(Colors.BOLD("Podaj imię gracza nr " + s + ":"));
    }

    public static int playerNameLen(String name){
        return name.length();
    }


    public static void kntGra(){

    }
    public static void archiwum(){

    }
    public static void ustawienia(){

    }
}