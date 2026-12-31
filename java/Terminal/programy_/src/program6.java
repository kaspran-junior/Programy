import java.util.Random;
import java.util.Scanner;

public class program6 {
    public static void main(String[] args){
        Scanner scn = new Scanner(System.in);
        Random rnd = new Random();

        System.out.println("witaj w quizie matematycznym(10 pytań)\nzrób to jaknajszbciej\nwciśnij ENTER aby zacząć");
        String w = scn.nextLine();
        long start = System.nanoTime();
        int pnt = 0;
        for (int i =0;i < 10;i++){
            int num1 = rnd.nextInt(11);
            int num2 = rnd.nextInt(11);
            int s = rnd.nextInt(2);
            //0 = dodawanie 1 = odejmowanie
            if (s == 0){
                System.out.println(num1 + "*" + num2 + "= ?");
                int userNum = scn.nextInt();
                int ans = num1 * num2;
                if (userNum == ans){
                    System.out.println("poprawna odp");
                    pnt += 1;
                }
                else{
                    System.out.println("zła odp");

                }
            }
            else{
                System.out.println(num1 + "+" + num2 + "= ?");
                int userNum = scn.nextInt();
                int ans = num1 + num2;
                if (userNum == ans){
                    System.out.println("poprawna odp");
                    pnt += 1;
                }
                else {
                    System.out.println("zła odp");
                }
            }
        }
        long end = System.nanoTime();
        double time = (end - start) / 1_000_000_000.0;
        System.out.println("koniec gry");
        System.out.println("twoj wynik to 10 / " + pnt);
        System.out.println("twój czas to " + time + "sekundy");

    }
}
