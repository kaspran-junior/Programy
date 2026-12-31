import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class program3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Podaj kwotę długu: ");
        double kwota = sc.nextDouble();
        sc.nextLine();

        System.out.print("Podaj datę terminu płatności (YYYY-MM-DD): ");
        LocalDate termin = LocalDate.parse(sc.nextLine());

        System.out.print("Podaj datę zapłaty (YYYY-MM-DD): ");
        LocalDate zaplata = LocalDate.parse(sc.nextLine());

        long dni = ChronoUnit.DAYS.between(termin, zaplata);

        if (dni <= 0) {
            System.out.println("Brak opóźnienia – brak odsetek.");
            return;
        }

        System.out.println("Liczba dni opóźnienia: " + dni);

        int ileOkresow = (int) Math.ceil(dni / 60.0);
        double[] stopy = new double[ileOkresow];

        System.out.println("Podaj stopy roczne (%) dla kolejnych okresów 60 dni:");

        for (int i = 0; i < ileOkresow; i++) {
            System.out.print("Okres " + (i+1) + ": ");
            stopy[i] = sc.nextDouble();
        }

        double sumaOdsetek = 0;
        long pozostaleDni = dni;

        for (int i = 0; i < ileOkresow; i++) {
            long dniWOkr = Math.min(60, pozostaleDni);
            double stopa = stopy[i];

            double odsetki = kwota * (stopa / 100) * dniWOkr / 365;
            sumaOdsetek += odsetki;

            pozostaleDni -= dniWOkr;
        }

        System.out.printf("\nOdsetki: %.2f zł\n", sumaOdsetek);
        System.out.printf("Do zapłaty razem: %.2f zł\n", kwota + sumaOdsetek);

        sc.close();
    }
}

