import java.util.Scanner;
import java.io.PrintWriter;
import java.io.*;

public class program8 {
    public static void main(String[] args) throws Exception {

        File plikBlokady = new File("blokada.txt");


        if (plikBlokady.exists()) {
            System.out.println("SYSTEM BLOCKED\nContact the administrator\n622-464-449");
            return;
        }

        // Dane pracowników
        pracownik a = new pracownik("xR4tW8qL", 58203941);
        pracownik b = new pracownik("7vB2nS1y", 10948572);
        pracownik c = new pracownik("mK9gH4fD", 67320149);
        pracownik d = new pracownik("pL0sX3jK", 42518630);
        pracownik e = new pracownik("2wQ7zT5v", 89031427);
        pracownik f = new pracownik("aS8dF3gH", 31275864);
        pracownik g = new pracownik("9nB1mX4c", 76402158);
        pracownik h = new pracownik("vC5xZ8qR", 12984305);
        pracownik i = new pracownik("tY2uI0pO", 60519283);
        pracownik j = new pracownik("kL7jH4gS", 48723610);
        pracownik k = new pracownik("8mN2bV5c", 93105472);
        pracownik l = new pracownik("1qW4eR7t", 21678945);
        pracownik m = new pracownik("zX0cE3vN", 54391028);
        pracownik n = new pracownik("hJ6kL9pQ", 87042531);
        pracownik o = new pracownik("4sD7fG1h", 39215864);
        pracownik p = new pracownik("5nM8bV2x", 71503492);
        pracownik q = new pracownik("rT4yU1iO", 10482756);
        pracownik r = new pracownik("pL3kJ6hG", 62938401);
        pracownik s = new pracownik("2xZ5cV8b", 45710293);

        Scanner sc = new Scanner(System.in);
        pracownik[] pracownicy = {a, b, c, d, e, f, g, h, i, j, k, l, m, n, o, p, q, r, s};


        for (int w = 0; w < 3; w++) {
            System.out.println("Attempt " + (w + 1) + " of 3");
            System.out.println("Enter login:");
            int userLogin = sc.nextInt();
            sc.nextLine();

            System.out.println("Enter password:");
            String userpassword = sc.nextLine();

            boolean znaleziono = false;
            for (int z = 0; z < pracownicy.length; z++) {
                if (pracownicy[z].login == userLogin && pracownicy[z].password.equals(userpassword)) {
                    znaleziono = true;
                    break;
                }
            }

            if (znaleziono) {
                System.out.println("SYSTEM UNLOCKED");
                return;
            } else {
                System.out.println("Wrong login or password.");
            }
        }


        System.out.println("SYSTEM BLOCKED\nContact the administrator\n622-464-449");
        PrintWriter zapisywacz = new PrintWriter(plikBlokady);
        zapisywacz.println("BLOCKED");
        zapisywacz.close();
    }
}
