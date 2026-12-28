import java.util.Scanner;

public class BMI_kalkulator{
    public static void main(String[] args){
        int s = 1;
        while (s == 1){
            System.out.println("ile ważysz(w kg)wpisz -1 aby wyjść");
            Scanner pytwg = new Scanner(System.in);
            double waga = pytwg.nextDouble();
            if (waga == -1){
                break;
            }

            System.out.println("ile masz wzostu(w cm)");
            Scanner pytwz = new Scanner(System.in);
            double wzrostt = pytwg.nextDouble();
            double wzrost = wzrostt / 100;

            double wzrostkw = wzrost * wzrost;

            double BMI = waga / wzrostkw;

            if (BMI <= 18.5){
                System.out.println("masz niedowagę");
                System.out.println(BMI);
            }
            else if (BMI <= 24.5){
                System.out.println("twoja waga jest prawidłowa ;)");
                System.out.println(BMI);
            }
            else if (BMI <= 29.9){
                System.out.println("masz nadwagę");
                System.out.println(BMI);
            }
            else if (BMI >= 30){
                System.out.println("jesteś otyły");
                System.out.println(BMI);
            }
        }
        System.out.println("KONIEC PROGRAMU");
    }
}
