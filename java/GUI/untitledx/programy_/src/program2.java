import java.util.Scanner;

public class program2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\nMENU");
            System.out.println("1 - kalkulator BMI");
            System.out.println("2 - info");
            System.out.println("0 - wyjście");

            String wyb = sc.nextLine();

            switch (wyb) {
                case "1":
                    kalkBMI(sc);
                    break;

                case "2":
                    System.out.println("Program liczy BMI (Body Mass Index).");
                    System.out.println("Naciśnij ENTER aby wrócić do menu");
                    sc.nextLine();
                    break;

                case "0":
                    System.out.println("Koniec programu.\nDo widzenia!");
                    sc.close();
                    return;

                default:
                    System.out.println("Niepoprawna fraza polecenia");
            }
        }
    }

    public static void kalkBMI(Scanner sc) {
        while (true) {
            System.out.println("Ile masz wzrostu (w cm)? [wpisz -1 aby wrócić]");
            int wzrost = sc.nextInt();

            if (wzrost == -1) {
                sc.nextLine();
                return;
            }

            System.out.println("Ile ważysz (w kg)?");
            double waga = sc.nextDouble();
            sc.nextLine();

            double wzrostM = wzrost / 100.0;
            double bmi = waga / (wzrostM * wzrostM);

            System.out.printf("Twoje BMI: %.2f\n", bmi);

            if (bmi < 18.5) {
                System.out.println("Masz niedowagę!");
            } else if (bmi < 25) {
                System.out.println("Twoja waga jest prawidłowa ;)");
            } else if (bmi < 30) {
                System.out.println("Masz nadwagę");
            } else {
                System.out.println("Jesteś otyły!");
            }
        }
    }
}