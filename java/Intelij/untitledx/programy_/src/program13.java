import java.util.Scanner;
import java.util.ArrayList;

public class program13 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        while(true) {
            ArrayList<Character> haslo = new ArrayList<>();
            System.out.println("podaj hasło");
            String s = sc.nextLine();
            for (int i = 0; i < s.length(); i++) {
                haslo.add(s.charAt(i));
            }
            if (haslo.size() < 8) {
                System.out.println("twoje hasło jest słabe\nhasło powinno mieć przynajmniej 8 znaków");
            }
        }
    }
}
