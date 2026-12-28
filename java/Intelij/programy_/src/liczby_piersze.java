import java.util.Scanner;

public class liczby_piersze {
     public static void main( String[] args) {
         Scanner sc = new Scanner(System.in);
         while(true) {
             System.out.println("podaj liczbę");
             int a = sc.nextInt();
             if (a == 0) {
                 System.out.println("to nie jest liczba pierwsza ani mieszana");
                 continue;
             } else if (a == 1) {
                 System.out.println("to nie jest liczba pierwsza ani mieszana");
                 continue;
             }
             int q = 0;
             for (int x = 2; x < a; x++) {
                 if (a % x == 0) {
                     q++;
                 }
             }
             if (q > 0) {
                 System.out.println("liczba nie jest pierwsza");
             } else {
                 System.out.println("Liczba jest pierwsza");
             }
         }
    }
}
