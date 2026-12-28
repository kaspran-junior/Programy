import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("============ GRA TYSIĄC ================");
        System.out.println("1. Nowa gra" +
                "\n2. Konynuuj grę" +
                "\n3. Archiwum" +
                "\n4. Ustawienia" +
                "\n0. Wyjście" +
                "\n\nPodaj opcje");

        String a = sc.nextLine();

        switch (a){
            case "1":
                nowaGra(sc);
            case "2":
                kntGra();
            case "3":
                archiwum();
            case "4":
                ustawienia();
            default:
                System.out.println("Zła opcja!\n");
        }
    }
    public static void nowaGra(Scanner sc){
        Arra
        System.out.println("\\033[H\\033[2J");
        System.out.println("============= NOWA GRA ==============");
        System.out.println("Podaj ilość graczy(2 - 4)\n");
        try{
           int g = sc.nextInt();
           int a = g;
           while (a < 0){
               System.out.println("Podaj imię gracza nr " + a);
               String gracz
           }

        }catch (InputMismatchException e){
            System.out.println("Podaj poprawną opcje");
            nowaGra(sc);
        }
    }

    public static void kntGra(){

    }
    public static void archiwum(){

    }
    public static void ustawienia(){

    }
}