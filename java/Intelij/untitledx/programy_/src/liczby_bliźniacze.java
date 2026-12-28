
import java.util.ArrayList;
import java.util.Scanner;

public class liczby_bliźniacze {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n0. liczby pierwsze");
            System.out.println("1. liczby bliźniacze");
            System.out.println("2. wyjście");

            String odp = sc.nextLine();

            if (odp.equals("2")) {
                break;
            }

            if (!odp.equals("0") && !odp.equals("1")) {
                System.out.println("Nieprawidłowa opcja!");
                continue;
            }

            System.out.println("Ile iteracji?");

            int pdo;

            try {
                pdo = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Podaj prawidłową liczbę!");
                continue;
            }

            if (pdo < 1) {
                System.out.println("Liczba iteracji musi być większa od 0!");
                continue;
            }

            boolean wydajnosc = false;

            if (pdo > 10000) {
                System.out.println(
                        "Proces może obciążyć procesor.\n" +
                                "Czy włączyć tryb wydajności? (y/n)"
                );

                String r = sc.nextLine();

                wydajnosc = r.equalsIgnoreCase("y");
            }

            if (odp.equals("0")) {

                if (wydajnosc) {
                    lp_void(pdo);
                } else {
                    ArrayList<Integer> wynik = lp(pdo);

                    for (int liczba : wynik) {
                        System.out.println(liczba);
                    }
                }

            } else {

                if (wydajnosc) {
                    lb_void(pdo);
                } else {
                    ArrayList<Integer> wynik = lb(lp(pdo));

                    for (int liczba : wynik) {
                        System.out.println(liczba);
                    }
                }
            }
        }

        sc.close();
    }

    // Sprawdzanie czy liczba jest pierwsza
    public static boolean czyPierwsza(int d) {

        if (d < 2) {
            return false;
        }

        for (int x = 2; x <= d / x; x++) {
            if (d % x == 0) {
                return false;
            }
        }

        return true;
    }

    // Zwykłe wyszukiwanie liczb pierwszych
    public static ArrayList<Integer> lp(int l) {

        ArrayList<Integer> pw = new ArrayList<>();

        int d = 2;

        for (int t = 0; t < l; t++) {

            if (czyPierwsza(d)) {
                pw.add(d);
            }

            d++;
        }

        return pw;
    }

    // Wydajne wyszukiwanie liczb pierwszych
    public static void lp_void(int l) {

        int d = 2;

        for (int t = 0; t < l; t++) {

            if (czyPierwsza(d)) {
                System.out.println(d);
            }

            d++;
        }
    }

    // Zwykłe wyszukiwanie liczb bliźniaczych
    public static ArrayList<Integer> lb(ArrayList<Integer> lp) {

        ArrayList<Integer> lba = new ArrayList<>();

        for (int w = 0; w < lp.size() - 1; w++) {

            if (lp.get(w + 1) - lp.get(w) == 2) {

                lba.add(lp.get(w));
                lba.add(lp.get(w + 1));
            }
        }

        return lba;
    }

    // Wydajne wyszukiwanie liczb bliźniaczych
    public static void lb_void(int l) {

        int poprzednia = 0;
        int d = 2;

        for (int t = 0; t < l; t++) {

            if (czyPierwsza(d)) {

                if (d - poprzednia == 2) {
                    System.out.println(
                            poprzednia + ", " + d
                    );
                }

                poprzednia = d;
            }

            d++;
        }
    }
}
