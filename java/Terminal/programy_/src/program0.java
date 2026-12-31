import java.util.Scanner;

public class program0 {
    public static void main(String[] args){
        System.out.print("ile masz lat?");
        Scanner pytanie = new Scanner(System.in);
        int lata = pytanie.nextInt();
        int wynik = lata * 365;
        int wynik2 = lata * 365 * 24;
        long wynik3 = (long) wynik2* 60;
        long wynik4 = (long) wynik3 * 60;
        System.out.println("masz już " + wynik + " dni" );
        System.out.println("masz już " + wynik2 + " godzin" );
        System.out.println("masz już " + wynik3 + " minut" );
        System.out.println("masz już " + wynik4 + " sekund" );
        pytanie.close();
    }
}
