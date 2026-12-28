import java.util.Scanner;

public class program4 {
    static int totalpkt = 0;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== QUIZ JAVA =====");
            System.out.println("1 - Przejdź do quizu");
            System.out.println("2 - INF");
            System.out.println("0 - Wyjście");

            String wybor = sc.nextLine();

            switch (wybor) {
                case "1":
                    urch(sc);
                    break;
                case "2":
                    System.out.println("ten quiz sprawdzi twoje umiejętności w javie\nwciśnij ENTER aby wrócić do menu");
                    sc.nextLine();
                    break;
                case "0":
                    System.out.println("Koniec quizu. Do widzenia!");
                    sc.close();
                    return;
                default:
                    System.out.println("Niepoprawny wybór!");
            }


        }

    }

    public static void urch(Scanner sc){
        int s = 0;

        while (s < 3){
            switch (s){
                case 0:
                    poziomLatwy(sc);
                    break;
                case 1:
                    poziomSredni(sc);
                    break;
                case 2:
                    poziomTrudny(sc);
                    break;
            }
            s++;
        }
    }


    static void poziomLatwy(Scanner sc) {
        String[] pytania = {
                "Jak nazywa się metoda startowa programu?",
                "Jakim słowem kluczowym tworzymy obiekt?",
                "Typ liczby całkowitej?",
                "Jak wypisać tekst w konsoli?",
                "Jak kończymy instrukcję?",
                "Pętla z licznikiem?",
                "Jak pobrać1" +
                        " dane z klawiatury?",
                "Jak zakończyć metodę?",
                "Operator równości?",
                "Od jakiego indeksu zaczyna się tablica?"
        };

        String[] odpowiedzi = {
                "main",
                "new",
                "int",
                "System.out.println",
                ";",
                "for",
                "Scanner",
                "return",
                "==",
                "0"
        };

        uruchomQuiz(sc, pytania, odpowiedzi, 1);
    }


    static void poziomSredni(Scanner sc) {
        String[] pytania = {
                "Instrukcja warunkowa w Javie?",
                "Pętla działająca dopóki warunek jest prawdziwy?",
                "Jak wyjść z pętli?",
                "Jak wyjść z metody?",
                "Typ logiczny?",
                "Jak sprawdzić długość tablicy?",
                "Operator logiczny AND?",
                "Jak porównać napisy?",
                "Jak wczytać int ze Scannera?",
                "Pakiet Scannera?"
        };

        String[] odpowiedzi = {
                "if",
                "while",
                "break",
                "return",
                "boolean",
                "length",
                "&&",
                "equals",
                "nextInt",
                "java.util"
        };

        uruchomQuiz(sc, pytania, odpowiedzi, 2);
    }


    static void poziomTrudny(Scanner sc) {
        String[] pytania = {
                "Modyfikator dostępu widoczny wszędzie?",
                "Jak nazywa się konstruktor?",
                "Typ zmiennoprzecinkowy?",
                "Słowo kluczowe do dziedziczenia?",
                "Jak sprawdzić brak obiektu?",
                "Klasa bazowa wszystkich klas?",
                "Jak utworzyć tablicę 5 intów?",
                "Instrukcja obsługi błędów?",
                "Operator logiczny OR?",
                "Słowo kluczowe interfejsu?"
        };

        String[] odpowiedzi = {
                "public",
                "nazwa klasy",
                "double",
                "extends",
                "null",
                "Object",
                "new int[5]",
                "try-catch",
                "||",
                "interface"
        };

        uruchomQuiz(sc, pytania, odpowiedzi, 3);
    }


    static void uruchomQuiz(Scanner sc, String[] pytania, String[] odpowiedzi, int s) {




            int punkty = 0;

            for (int i = 0; i < pytania.length; i++) {
                System.out.println((i + 1) + ". " + pytania[i]);
                String odp = sc.nextLine();

                if (odp.equalsIgnoreCase(odpowiedzi[i])) {
                    punkty++;
                }
            }

            System.out.println("Twój wynik: " + punkty + " / " + pytania.length);
            totalpkt += punkty;
            if (s == 3){
                System.out.println("Koniec programu\ntwój końcowy wynik to " + totalpkt + " / 30");
            }
            System.out.println("Naciśnij ENTER przejsć do następnego poziomu");
            sc.nextLine();



    }
}

