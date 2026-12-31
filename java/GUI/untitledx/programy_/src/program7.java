import java.util.*;

class Score {
    String name;
    int points;
    double time;

    public Score(String name, int points, double time) {
        this.name = name;
        this.points = points;
        this.time = time;
    }
}

public class program7 {
    static boolean newRound = true;
    static List<Score> ranking = new ArrayList<>();

    public static void main(String[] args) {

        Scanner scn = new Scanner(System.in);
        Random rnd = new Random();
        while(newRound) {
            System.out.println("Podaj swoje imię:");
            String playerName = scn.nextLine();

            System.out.println("Wciśnij ENTER aby zacząć");
            scn.nextLine();

            long start = System.nanoTime();
            int pnt = 0;

            for (int i = 0; i < 10; i++) {

                int num1 = rnd.nextInt(11);
                int num2 = rnd.nextInt(11);
                int s = rnd.nextInt(2);
                int correct;

                if (s == 0) {
                    System.out.println(num1 + " * " + num2 + " = ?");
                    correct = num1 * num2;
                } else {
                    System.out.println(num1 + " + " + num2 + " = ?");
                    correct = num1 + num2;
                }

                int answer = scn.nextInt();

                if (answer == correct) {
                    pnt++;
                }
            }

            long end = System.nanoTime();
            double time = (end - start) / 1_000_000_000.0;


            System.out.println("\nWynik: " + pnt + " / 10");
            System.out.println("Czas: " + String.format("%.2f", time) + " sek");

            // Dodanie do listy
            ranking.add(new Score(playerName, pnt, time));

            //  Sortowanie
            ranking.sort((a, b) -> {
                if (b.points != a.points)
                    return b.points - a.points; // więcej punktów lepiej
                else
                    return Double.compare(a.time, b.time); // krótszy czas lepszy
            });

            //  Ograniczenie do TOP 50
            if (ranking.size() > 50) {
                ranking = new ArrayList<>(ranking.subList(0, 50));
            }

            //  Wyświetlenie
            System.out.println("\n=== RANKING TOP 50 ===");

            for (int i = 0; i < ranking.size(); i++) {
                Score s = ranking.get(i);
                System.out.println((i + 1) + ". " + s.name +
                        " | Punkty: " + s.points +
                        " | Czas: " + String.format("%.2f", s.time) + " sek");
            }
            System.out.println("nowa runda?\n0 = tak\n1 = nie");
            byte q = scn.nextByte();
            scn.nextLine();

            if (q == 1){
                newRound = false;
                scn.close();
            }
        }

        scn.close();
    }
}