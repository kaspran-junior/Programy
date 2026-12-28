import java.util.Scanner;

public class program1 {
    public static void main(String[] args) {
        int s = 0;
        Scanner skaner = new Scanner(System.in);

        while (s == 0) {
            System.out.println("\nIle klient ma lat? (wpisz -1 żeby wyjść)");
            int wiek = skaner.nextInt();

            if (wiek == -1) {
                s = 1;
            } else if (wiek < 18) {
                System.out.println("Bilet ulgowy - 15zł");
            } else if (wiek >= 65) {

                System.out.println("Bilet seniora - 10zł");
            }else if (wiek > 124) {
                System.out.println("rekord Guines'a !");
            }
            else {

                System.out.println("Bilet normalny - 25zł");
            }
        }
        System.out.println("Koniec programu.");
    }
}
