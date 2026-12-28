import java.io.IOException;
import java.util.*;
import java.io.File;




public class wisielec {
    File kodTestowy = new File("kodTestowy");
    File kodAdmin = new File("kodAdmin");
    File IloscSlow = new File("IloscSlow");
    File znaki = new File("znaki");

    Scanner sc = new Scanner(System.in);
    Random rn = new Random();
    ArrayList<String> words = new ArrayList<>(List.of(
            "samochód", "bułka", "rower", "drzewo", "telefon",
            "okno", "stół", "krzesło", "książka", "lampka",
            "pies", "kot", "chmura", "słońce", "księżyc",
            "zegarek", "plecak", "długopis", "kartka", "monitor",
            "klawiatura", "mysz", "drukarka", "kabel", "router",
            "lodówka", "czajnik", "kubek", "talerz", "łyżka",
            "widelec", "nóż", "buty", "kurtka", "czapka",
            "szalik", "spodnie", "koszula", "biurko", "szafa",
            "drzwi", "podłoga", "sufit", "ściana", "ogród",
            "kwiat", "trawa", "rzeka", "góra", "las", "kibel", "wykałaczka"
    ));


    String rndWord = words.get(rn.nextInt(words.size()));
    char[] word = new char[rndWord.length()];
    int lives = 10;

    public void play() throws InterruptedException{
        try{
            Scanner fsc = new Scanner(kodTestowy);
            Scanner fscd = new Scanner(kodAdmin);
            Scanner fscs = new Scanner(IloscSlow);
            Scanner fsca = new Scanner(znaki);

        }catch(IOException e){
            System.out.println("błąd odczytu pliku");
        }
        Arrays.fill(word, '_');
        System.out.println("start gry");
        System.out.println("wciśnij ENTER aby zacząć");
        String d = sc.nextLine();
        switch (d){
            case "@!@@!":
            System.out.println("właczenie trybu testowego");
            Thread.sleep(300);
            System.out.println("podane słowo to " + rndWord);
            System.out.println("================================");
            break;
            case "29557" :
                System.out.println("właczenie trybu administratora");
                Thread.sleep(300);
                System.out.println("jakie zmienne chcesz zmienić" +
                        "1 - kod testowy" +
                        "2 - kod administratora" +
                        "3 - ilość słów do wylosowania" +
                        "4 - _______  => np. #######" +
                        "5 - wyloguj");
                int w = sc.nextInt();
                sc.nextLine();
                switch (w){

                }
                System.out.println("================================");
                break;
        }
        boolean gra = true;
        long start = System.nanoTime();
        while(!gameEnded()){
            System.out.println("\nżycia " + lives + "\n");
            System.out.println(String.valueOf(word));

            System.out.println("\npodaj litere");

            char userLeter = sc.nextLine().charAt(0);

            sprawdzenie(userLeter);
        }
        long end = System.nanoTime();
        double time = (end - start) / 1_000_000_000.0;
        double tTG = Math.round(time * 10_000_000.0)/10_000_000.0;

        if(!(lives == 0)) {
            System.out.println(String.valueOf(word));
            System.out.println("\nKONIEC GRY\nwylosowane słowo to " + rndWord);
            System.out.println("GRATULACJE");
            System.out.println("\ntwój czas to " + tTG);
            System.exit(0);
        }else {
            System.out.println("\nKONIEC GRY\nPRZEGRAŁEŚ\nwylosowane słowo to " + rndWord);
            System.exit(0);
        }
    }


    private boolean gameEnded() {
        return rndWord.equals(String.valueOf(word)) || lives < 0;
    }

    private void sprawdzenie(char userLeter) {
        boolean foundLetter = false;
        for(int s = 0;s < word.length;s++){
            if(userLeter == rndWord.charAt(s)) {
                word[s] = userLeter;
                foundLetter = true;
            }
        }
        if(!foundLetter){
            System.out.println("niestety nie ma takiej litery");
            lives -= 1;
        }
    }

}
