import java.util.Scanner;

public class BMI {

     Scanner skaner = new Scanner(System.in);
    static void kalkulator() {
        Scanner skaner = new Scanner(System.in);

        while (true) {
            System.out.println("ile ważysz (w kg) wpisz -1 aby wyjść");
            double waga = skaner.nextDouble();

            if (waga == -1) {
                kalkulator();
            }

            System.out.println("ile masz wzrostu (w cm)");
            double wzrostCm = skaner.nextDouble();
            double wzrost = wzrostCm / 100;

            double bmi = waga / (wzrost * wzrost);

            if (bmi <= 18.5) {
                System.out.println("masz niedowagę");
            } else if (bmi <= 24.9) {
                System.out.println("twoja waga jest prawidłowa ;)");
            } else if (bmi <= 29.9) {
                System.out.println("masz nadwagę");
            } else {
                System.out.println("jesteś otyły");
            }
        }
    }
    public static void main(String[] args) {

        while (true){Scanner skaner = new Scanner(System.in);
            System.out.println("menu: 0 - kalkulator   1 - info    2 - wyjdź");
            int menu = skaner.nextInt();
            switch (menu) {
                case 0:
                    kalkulator();
                    break;
                case 1:
                    System.out.println("Program liczy BMI za pomocą specjalnego algoytmu(wciśnij 1 aby wyjść)");
                    String test = skaner.nextLine();
                    if (test.equals("1")){
                        continue;
                    }
                    else{
                       System.out.println("wpisz poprawną frazę polecenia");
                    }
                    break;
                case 2:
                    System.out.println("Do widzenia!");
                    break;
                default:
                    System.out.println("Nieprawidłowa opcja");
        }
        System.out.println("KONIEC PROGRAMU");
    }



    }
}
