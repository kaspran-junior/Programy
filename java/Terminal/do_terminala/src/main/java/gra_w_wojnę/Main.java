
package gra_w_wojne;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Main {

    public static class Colors {
        public static final String RESET = "\033[0m";

        public static final String RED = "\033[31m";
        public static final String GREEN = "\033[32m";
        public static final String YELLOW = "\033[33m";
        public static final String BLUE = "\033[34m";
        public static final String PURPLE = "\033[35m";
        public static final String CYAN = "\033[36m";

        public static final String BOLD = "\033[1m";
    }

    // Kolorowanie kart
    public static String kolorujKarte(String karta) {
        String kolor = karta.substring(karta.length() - 1);

        switch (kolor) {
            case "♠":
                return Colors.BLUE + karta + Colors.RESET;

            case "♥":
                return Colors.YELLOW + karta + Colors.RESET;

            case "♦":
                return Colors.RED + karta + Colors.RESET;

            case "♣":
                return Colors.GREEN + karta + Colors.RESET;

            default:
                return karta;
        }
    }

    // Zamiana figur na wartości liczbowe
    public static int wartosc(String karta) {
        String wartosc = karta.substring(0, karta.length() - 1);

        switch (wartosc) {
            case "J": return 11;
            case "Q": return 12;
            case "K": return 13;
            case "A": return 14;
            default: return Integer.parseInt(wartosc);
        }
    }

    // Porównywanie kart
    public static int por(String k1, String k2) {
        return Integer.compare(wartosc(k1), wartosc(k2));
    }

    static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rnd = new Random();

        ArrayList<String> talia = new ArrayList<>(List.of(

                // PIK
                "A♠","2♠","3♠","4♠","5♠","6♠","7♠",
                "8♠","9♠","10♠","J♠","Q♠","K♠",

                // KIER
                "A♥","2♥","3♥","4♥","5♥","6♥","7♥",
                "8♥","9♥","10♥","J♥","Q♥","K♥",

                // KARO
                "A♦","2♦","3♦","4♦","5♦","6♦","7♦",
                "8♦","9♦","10♦","J♦","Q♦","K♦",

                // TREFL
                "A♣","2♣","3♣","4♣","5♣","6♣","7♣",
                "8♣","9♣","10♣","J♣","Q♣","K♣"
        ));

        ArrayList<String> komputer = new ArrayList<>();
        ArrayList<String> gracz = new ArrayList<>();

        // Losowanie kart
        while (!talia.isEmpty()) {

            int g = rnd.nextInt(talia.size());

            if (komputer.size() == gracz.size()) {
                komputer.add(talia.remove(g));
            } else {
                gracz.add(talia.remove(g));
            }
        }

        // Wyświetlenie początkowych talii
        System.out.println(Colors.BOLD + Colors.CYAN
                + "\n===== TWOJA TALIA ====="
                + Colors.RESET);

        for (String karta : gracz) {
            System.out.print(kolorujKarte(karta) + " ");
        }

        System.out.println("\n");

        System.out.println(Colors.BOLD + Colors.PURPLE
                + "===== TALIA KOMPUTERA ====="
                + Colors.RESET);

        for (String karta : komputer) {
            System.out.print(kolorujKarte(karta) + " ");
        }

        System.out.println("\n");

        System.out.println(Colors.BOLD + Colors.GREEN
                + "Aby zacząć, wciśnij ENTER!"
                + Colors.RESET);

        sc.nextLine();

        // Główna pętla gry
        while (!komputer.isEmpty() && !gracz.isEmpty()) {

            String kk = komputer.getFirst();
            String kg = gracz.getFirst();

            System.out.println(Colors.BOLD + Colors.PURPLE
                    + "\nKOMPUTER ==> "
                    + Colors.RESET + kolorujKarte(kk));

            System.out.println(Colors.CYAN
                    + "Naciśnij ENTER"
                    + Colors.RESET);

            sc.nextLine();

            System.out.println(Colors.BOLD + Colors.CYAN
                    + "GRACZ ==> "
                    + Colors.RESET + kolorujKarte(kg));

            int w = por(kg, kk);

            komputer.removeFirst();
            gracz.removeFirst();

            if (w > 0) {

                System.out.println(Colors.BOLD + Colors.GREEN
                        + "\n★ WYGRAŁEŚ! ★"
                        + Colors.RESET);

                gracz.addLast(kg);
                gracz.addLast(kk);

            } else if (w < 0) {

                System.out.println(Colors.BOLD + Colors.RED
                        + "\n✖ PRZEGRAŁEŚ!"
                        + Colors.RESET);

                komputer.addLast(kk);
                komputer.addLast(kg);

            } else {

                System.out.println(Colors.BOLD + Colors.YELLOW
                        + "\n⚖ REMIS! ⚖"
                        + Colors.RESET);

                komputer.addLast(kk);
                gracz.addLast(kg);
            }

            System.out.println(Colors.CYAN
                    + "\nTwoje karty: "
                    + Colors.BOLD + gracz.size()
                    + Colors.RESET);

            System.out.println(Colors.PURPLE
                    + "Karty komputera: "
                    + Colors.BOLD + komputer.size()
                    + Colors.RESET);

            System.out.println(Colors.YELLOW
                    + "\nNaciśnij ENTER, aby kontynuować..."
                    + Colors.RESET);

            sc.nextLine();
        }

        // Koniec gry
        System.out.println(Colors.BOLD + Colors.YELLOW
                + "\n========== KONIEC GRY =========="
                + Colors.RESET);

        if (gracz.isEmpty()) {

            System.out.println(Colors.BOLD + Colors.RED
                    + "PRZEGRAŁEŚ! WYGRAŁ KOMPUTER!"
                    + Colors.RESET);

        } else {

            System.out.println(Colors.BOLD + Colors.GREEN
                    + "GRATULACJE! WYGRAŁEŚ CAŁĄ GRĘ!"
                    + Colors.RESET);
        }

        sc.close();
    }
}
