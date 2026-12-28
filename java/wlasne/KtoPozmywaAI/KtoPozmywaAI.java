import java.util.*;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Kto Pozmywa? - konsolowy doradca Monte Carlo (Wersja kolorowa / UI+).
 *
 * Java 21+ (dziala rowniez na Java 27).
 * Uwaga: Wymaga terminala obslugujacego kody ANSI (Linux Mint, GNOME Terminal, Windows Terminal, macOS).
 */
public class KtoPozmywaAI {
    // --- KODY KOLOROW ANSI ---
    static final String RESET  = "\u001B[0m";
    static final String BOLD   = "\u001B[1m";
    static final String DIM    = "\u001B[2m";

    static final String RED    = "\u001B[91m";
    static final String GREEN  = "\u001B[92m";
    static final String YELLOW = "\u001B[93m";
    static final String BLUE   = "\u001B[94m";
    static final String PURPLE = "\u001B[95m";
    static final String CYAN   = "\u001B[96m";
    static final String WHITE  = "\u001B[97m";

    // --- KONFIGURACJA GRY ---
    static final int SIMULATIONS = 100_000;
    static final int MAX_PLIES = 180;
    static final String[] TYPES = {
        "DESER", "DANIE", "NAPOJE", "WIDELCE", "ZUPA", "NOZE"
    };
    static final String[] COLORS = {"RED", "GREEN", "BLUE", "PURPLE"};
    static final Scanner IN = new Scanner(System.in);

    static String colorize(String colorName) {
        if (colorName == null) return WHITE + "CZYSTY" + RESET;
        return switch (colorName) {
            case "RED"    -> RED + BOLD + "RED" + RESET;
            case "GREEN"  -> GREEN + BOLD + "GREEN" + RESET;
            case "BLUE"   -> BLUE + BOLD + "BLUE" + RESET;
            case "PURPLE" -> PURPLE + BOLD + "PURPLE" + RESET;
            default       -> colorName;
        };
    }

    static final class Tile {
        final String type;
        String color;       // null = nieodkryty kolor czystej strony
        boolean dirty;

        Tile(String type, String color, boolean dirty) {
            this.type = type;
            this.color = color;
            this.dirty = dirty;
        }
        Tile copy() { return new Tile(type, color, dirty); }
    }

    static final class Move {
        final int fromPlayer, fromSlot, toPlayer, toSlot;
        final boolean flip;

        Move(int fp, int fs, int tp, int ts, boolean flip) {
            fromPlayer = fp; fromSlot = fs; toPlayer = tp; toSlot = ts; this.flip = flip;
        }

        public String toPlainString() {
            if (flip) return "ODWROC " + TYPES[fromSlot] + " u gracza " + (fromPlayer + 1);
            return "PRZENIES: G" + (fromPlayer + 1) + " [" + TYPES[fromSlot] + "] -> G"
                + (toPlayer + 1) + " [" + TYPES[toSlot] + "]";
        }

        @Override
        public String toString() {
            if (flip) {
                return YELLOW + BOLD + "ODWROC " + RESET + CYAN + TYPES[fromSlot] + RESET
                    + " u " + BOLD + "Gracza " + (fromPlayer + 1) + RESET;
            }
            return GREEN + BOLD + "PRZENIES: " + RESET
                + "Gracz " + (fromPlayer + 1) + " [" + CYAN + TYPES[fromSlot] + RESET + "] "
                + BOLD + "--> " + RESET
                + "Gracz " + (toPlayer + 1) + " [" + CYAN + TYPES[toSlot] + RESET + "]";
        }
    }

    static final class State {
        final int players;
        int turn;
        ArrayList<Tile>[][] stacks;

        @SuppressWarnings("unchecked")
        State(int players) {
            this.players = players;
            stacks = (ArrayList<Tile>[][]) new ArrayList[players][6];
            for (int p = 0; p < players; p++)
                for (int s = 0; s < 6; s++) stacks[p][s] = new ArrayList<>();
        }

        State copy() {
            State n = new State(players);
            n.turn = turn;
            for (int p = 0; p < players; p++)
                for (int s = 0; s < 6; s++)
                    for (Tile t : stacks[p][s]) n.stacks[p][s].add(t.copy());
            return n;
        }

        int count(int p) {
            int n = 0;
            for (int s = 0; s < 6; s++) n += stacks[p][s].size();
            return n;
        }
    }

    static List<Move> legalMoves(State st) {
        ArrayList<Move> out = new ArrayList<>();
        int p = st.turn;
        for (int s = 0; s < 6; s++) {
            ArrayList<Tile> a = st.stacks[p][s];
            if (!a.isEmpty() && !a.get(a.size() - 1).dirty)
                out.add(new Move(p, s, p, s, true));
        }
        for (int from = 0; from < 6; from++) {
            ArrayList<Tile> src = st.stacks[p][from];
            if (src.isEmpty()) continue;
            Tile top = src.get(src.size() - 1);
            if (!top.dirty) continue;
            for (int tp = 0; tp < st.players; tp++)
                for (int to = 0; to < 6; to++) {
                    if (tp == p && to == from) continue;
                    ArrayList<Tile> dst = st.stacks[tp][to];
                    if (dst.isEmpty()) continue;
                    Tile target = dst.get(dst.size() - 1);
                    if (target.dirty && (top.type.equals(target.type) ||
                                         Objects.equals(top.color, target.color)))
                        out.add(new Move(p, from, tp, to, false));
                }
        }
        return out;
    }

    static void apply(State st, Move m) {
        if (m.flip) {
            Tile t = st.stacks[m.fromPlayer][m.fromSlot]
                .get(st.stacks[m.fromPlayer][m.fromSlot].size() - 1);
            t.dirty = true;
            if (t.color == null) throw new IllegalStateException("Brak wylosowanego koloru.");
        } else {
            ArrayList<Tile> src = st.stacks[m.fromPlayer][m.fromSlot];
            ArrayList<Tile> dst = st.stacks[m.toPlayer][m.toSlot];
            dst.addAll(src);
            src.clear();
        }
        st.turn = (st.turn + 1) % st.players;
    }

    static void completeHiddenColors(State st, Random rng) {
        for (String type : TYPES) {
            ArrayList<String> remaining = new ArrayList<>(Arrays.asList(COLORS));
            ArrayList<Tile> hidden = new ArrayList<>();
            for (int p = 0; p < st.players; p++)
                for (int s = 0; s < 6; s++)
                    for (Tile t : st.stacks[p][s])
                        if (t.type.equals(type)) {
                            if (t.dirty && t.color != null) remaining.remove(t.color);
                            else if (!t.dirty) hidden.add(t);
                        }
            Collections.shuffle(remaining, rng);
            if (hidden.size() > remaining.size())
                throw new IllegalArgumentException("Niespojna pula kolorow dla typu " + type +
                    ". Sprawdz, czy nie wpisano tego samego koloru dwa razy.");
            for (int i = 0; i < hidden.size(); i++) hidden.get(i).color = remaining.get(i);
        }
    }

    static double scoreFor(State st, int aiPlayer) {
        int mine = st.count(aiPlayer), maxOther = 0, maxAll = 0;
        for (int p = 0; p < st.players; p++) {
            int c = st.count(p);
            maxAll = Math.max(maxAll, c);
            if (p != aiPlayer) maxOther = Math.max(maxOther, c);
        }
        double score = (maxOther - mine) / (double) 24;
        if (mine < maxAll) score += 0.15;
        if (mine == maxAll) score -= 0.10;
        return score;
    }

    static double rollout(State start, int aiPlayer, Random rng) {
        State st = start.copy();
        int plies = 0;
        while (plies++ < MAX_PLIES) {
            List<Move> moves = legalMoves(st);
            if (moves.isEmpty()) break;
            Move m = moves.get(rng.nextInt(moves.size()));
            apply(st, m);
        }
        return scoreFor(st, aiPlayer);
    }

    static final class Result {
        Move move;
        double mean;
        double wins;
        Result(Move m) { move = m; }
    }

    static List<Result> analyse(State visible, int aiPlayer) {
        List<Move> candidates = legalMoves(visible);
        if (candidates.isEmpty()) return List.of();
        ArrayList<Result> results = new ArrayList<>();
        for (Move m : candidates) results.add(new Result(m));

        for (Result r : results) {
            double total = 0, wins = 0;
            for (int i = 0; i < SIMULATIONS; i++) {
                Random rng = ThreadLocalRandom.current();
                State sample = visible.copy();
                completeHiddenColors(sample, rng);
                apply(sample, r.move);
                double value = rollout(sample, aiPlayer, rng);
                total += value;
                if (value > 0) wins++;
            }
            r.mean = total / SIMULATIONS;
            r.wins = wins / SIMULATIONS;
        }
        results.sort((a, b) -> Double.compare(b.mean, a.mean));
        return results;
    }

    static String readLine(String prompt) {
        System.out.print(prompt);
        return IN.nextLine().trim();
    }

    static int askPlayers() {
        while (true) {
            try {
                int players = Integer.parseInt(readLine(BOLD + "Liczba graczy (2-4): " + RESET));
                if (players >= 2 && players <= 4) return players;
            } catch (Exception ignored) {}
            System.out.println(RED + "Blad: Podaj 2, 3 albo 4." + RESET);
        }
    }

    static int askStartingPlayer(int players) {
        while (true) {
            try {
                int turn = Integer.parseInt(readLine(BOLD + "Kto zaczyna / czyja kolej? Numer gracza (1-" + players + "): " + RESET));
                if (turn >= 1 && turn <= players) return turn - 1;
            } catch (Exception ignored) {}
            System.out.println(RED + "Blad: Niepoprawny numer gracza." + RESET);
        }
    }

    static State createInitialState() {
        int players = askPlayers();
        State st = new State(players);
        for (int p = 0; p < players; p++) {
            for (int s = 0; s < 6; s++) {
                st.stacks[p][s].add(new Tile(TYPES[s], null, false));
            }
        }
        st.turn = askStartingPlayer(players);
        validate(st);
        return st;
    }

    static State readState() {
        int players = askPlayers();
        State st = new State(players);
        System.out.println("\n" + CYAN + BOLD + "INSTRUKCJA WPROWADZANIA:" + RESET);
        System.out.println("  * Wprowadz pola kazdego gracza po kolei.");
        System.out.println("  * Stos wpisuj " + BOLD + "od spodu do gory" + RESET + ", oddzielajac przecinkiem.");
        System.out.println("  * Format: " + YELLOW + "TYP/C" + RESET + " (czysty) lub " + YELLOW + "TYP/KOLOR" + RESET + " (brudny).");
        System.out.println("  * Kolory: " + colorize("RED") + ", " + colorize("GREEN") + ", " + colorize("BLUE") + ", " + colorize("PURPLE") + ". Puste pole: " + BOLD + "-" + RESET);
        System.out.println(DIM + "  Przyklad: DESER/RED,DANIE/BLUE\n" + RESET);

        for (int p = 0; p < players; p++) {
            System.out.println(CYAN + "=== GRACZ " + (p + 1) + " ===" + RESET);
            for (int s = 0; s < 6; s++) {
                while (true) {
                    String raw = readLine(String.format("  %-8s: ", TYPES[s]));
                    try {
                        if (raw.equals("-")) break;
                        String[] parts = raw.split(",");
                        for (String part : parts) {
                            String[] x = part.trim().toUpperCase(Locale.ROOT).split("/");
                            if (x.length != 2 || !Arrays.asList(TYPES).contains(x[0]))
                                throw new IllegalArgumentException("Uzyj formatu TYP/C lub TYP/KOLOR.");
                            if (x[1].equals("C"))
                                st.stacks[p][s].add(new Tile(x[0], null, false));
                            else if (Arrays.asList(COLORS).contains(x[1]))
                                st.stacks[p][s].add(new Tile(x[0], x[1], true));
                            else throw new IllegalArgumentException("Nieznany kolor/stan: " + x[1]);
                        }
                        break;
                    } catch (Exception e) {
                        st.stacks[p][s].clear();
                        System.out.println(RED + "  [!] Blad: " + e.getMessage() + RESET);
                    }
                }
            }
        }
        st.turn = askStartingPlayer(players);
        validate(st);
        return st;
    }

    static void validate(State st) {
        int[] counts = new int[6];
        for (int p = 0; p < st.players; p++)
            for (int s = 0; s < 6; s++)
                for (Tile t : st.stacks[p][s]) {
                    int idx = Arrays.asList(TYPES).indexOf(t.type);
                    counts[idx]++;
                }
        for (int i = 0; i < 6; i++)
            if (counts[i] != st.players)
                throw new IllegalArgumentException("Na planszy powinno byc " + st.players +
                    " elementow typu " + TYPES[i] + ", a wpisano " + counts[i] + ".");
        for (String type : TYPES) {
            HashSet<String> seen = new HashSet<>();
            for (int p = 0; p < st.players; p++)
                for (int s = 0; s < 6; s++)
                    for (Tile t : st.stacks[p][s])
                        if (t.type.equals(type) && t.dirty && !seen.add(t.color))
                            throw new IllegalArgumentException("Powtorzony kolor " + t.color +
                                " dla typu " + type + ". Sprawdz wpisane elementy.");
        }
    }

    static void printState(State st) {
        System.out.println("\n" + BOLD + "STAN PLANSZY " + DIM + "(stos od spodu do gory):" + RESET);
        for (int p = 0; p < st.players; p++) {
            boolean isTurn = (p == st.turn);
            String playerHeader = isTurn
                ? YELLOW + BOLD + ">> GRACZ " + (p + 1) + " (AKTYWNY) " + RESET
                : CYAN + BOLD + "   GRACZ " + (p + 1) + " " + RESET;

            int count = st.count(p);
            String countColor = (count >= 8) ? RED : (count >= 5 ? YELLOW : GREEN);

            System.out.println(playerHeader + "| naczyn: " + countColor + BOLD + count + RESET);

            for (int s = 0; s < 6; s++) {
                System.out.printf("     %-8s: ", TYPES[s]);
                if (st.stacks[p][s].isEmpty()) {
                    System.out.println(DIM + "-" + RESET);
                } else {
                    for (int i = 0; i < st.stacks[p][s].size(); i++) {
                        Tile t = st.stacks[p][s].get(i);
                        String stateStr = t.dirty ? colorize(t.color) : (WHITE + "CZYSTY" + RESET);
                        System.out.print(t.type + "/" + stateStr);
                        if (i + 1 < st.stacks[p][s].size()) System.out.print(DIM + " -> " + RESET);
                    }
                    System.out.println();
                }
            }
            System.out.println();
        }
    }

    static Set<String> availableColorsForType(State st, String type) {
        Set<String> available = new LinkedHashSet<>(Arrays.asList(COLORS));
        for (int p = 0; p < st.players; p++) {
            for (int s = 0; s < 6; s++) {
                for (Tile t : st.stacks[p][s]) {
                    if (t.type.equals(type) && t.dirty && t.color != null) {
                        available.remove(t.color);
                    }
                }
            }
        }
        return available;
    }

    static String formatScore(double mean) {
        String color = (mean > 0.05) ? GREEN : (mean < -0.05 ? RED : YELLOW);
        return String.format(Locale.US, "%s%+.4f%s", color, mean, RESET);
    }

    static void printRecommendations(List<Result> results, long elapsedMs) {
        System.out.println("\n" + CYAN + BOLD + "+--- REKOMENDACJA AI (czas: " + String.format(Locale.US, "%.2f", elapsedMs / 1000.0) + " s) ---+" + RESET);
        int limit = Math.min(5, results.size());
        for (int i = 0; i < limit; i++) {
            Result r = results.get(i);
            String prefix = (i == 0) ? (GREEN + BOLD + " * 1. " + RESET) : ("   " + (i + 1) + ". ");
            int pad = Math.max(1, 46 - r.move.toPlainString().length());
            String spaces = " ".repeat(pad);

            System.out.printf(Locale.US, "%s%s%socena: %s  (szansa: %s%.1f%%%s)%n",
                prefix,
                r.move.toString(),
                spaces,
                formatScore(r.mean),
                BOLD, r.wins * 100, RESET);
        }
        System.out.println(CYAN + BOLD + "+----------------------------------------------+" + RESET);
    }

    static void playFullGame(State st) {
        int moveNumber = 1;
        while (true) {
            System.out.println("\n" + CYAN + BOLD + "==================================================" + RESET);
            System.out.println(CYAN + BOLD + "                     TURA #" + moveNumber + RESET);
            System.out.println(CYAN + BOLD + "==================================================" + RESET);
            printState(st);

            List<Move> moves = legalMoves(st);
            if (moves.isEmpty()) {
                System.out.println("\n" + YELLOW + BOLD + "Brak legalnego ruchu dla Gracza " + (st.turn + 1) + ". Runda zakonczona!" + RESET);
                showLoser(st);
                break;
            }

            int currentPlayer = st.turn;
            System.out.println(DIM + "Analizuje " + moves.size() + " mozliwych ruchow dla Gracza " + (currentPlayer + 1) + "..." + RESET);
            long start = System.currentTimeMillis();
            List<Result> results = analyse(st, currentPlayer);
            long elapsed = System.currentTimeMillis() - start;

            printRecommendations(results, elapsed);

            Move chosenMove = null;
            while (chosenMove == null) {
                System.out.println("\n" + BOLD + "Ktory ruch zostal wykonany przy stole?" + RESET);
                for (int i = 0; i < moves.size(); i++) {
                    String tag = moves.get(i).equals(results.get(0).move) ? (GREEN + " [AI]" + RESET) : "";
                    System.out.println("  " + BOLD + "[" + (i + 1) + "]" + RESET + " " + moves.get(i) + tag);
                }
                System.out.println("  " + RED + "[0]" + RESET + " Przerwij i zakoncz program");
                String choiceStr = readLine(BOLD + "Wybierz numer ruchu (Enter = rekomendowany nr 1): " + RESET);

                if (choiceStr.isEmpty()) {
                    chosenMove = results.get(0).move;
                } else if (choiceStr.equals("0")) {
                    System.out.println(YELLOW + "Przerwano rozgrywke." + RESET);
                    return;
                } else {
                    try {
                        int idx = Integer.parseInt(choiceStr) - 1;
                        if (idx >= 0 && idx < moves.size()) {
                            chosenMove = moves.get(idx);
                        } else {
                            System.out.println(RED + "Niepoprawny numer ruchu." + RESET);
                        }
                    } catch (NumberFormatException e) {
                        System.out.println(RED + "Wpisz liczbe." + RESET);
                    }
                }
            }

            if (chosenMove.flip) {
                ArrayList<Tile> stack = st.stacks[chosenMove.fromPlayer][chosenMove.fromSlot];
                Tile top = stack.get(stack.size() - 1);
                Set<String> available = availableColorsForType(st, top.type);

                while (true) {
                    System.out.print("Jaki kolor odslonieto dla " + CYAN + top.type + RESET + " [");
                    boolean first = true;
                    for (String c : available) {
                        if (!first) System.out.print(", ");
                        System.out.print(colorize(c));
                        first = false;
                    }
                    String colorInput = readLine("]? ").toUpperCase(Locale.ROOT);

                    if (available.contains(colorInput)) {
                        top.color = colorInput;
                        break;
                    }
                    System.out.println(RED + "Niepoprawny lub juz wykorzystany kolor." + RESET);
                }
            }

            apply(st, chosenMove);
            validate(st);
            moveNumber++;
        }
    }

    public static void main(String[] args) {
        System.out.println(CYAN + BOLD + "==================================================" + RESET);
        System.out.println(CYAN + BOLD + "          KTO POZMYWA? - AI MONTE CARLO" + RESET);
        System.out.println(DIM  + "             100 000 symulacji na ruch" + RESET);
        System.out.println(CYAN + BOLD + "==================================================" + RESET);
        System.out.println(BOLD + "Wybierz tryb dzialania:" + RESET);
        System.out.println("  " + GREEN + BOLD + "1" + RESET + " - Pelna rozgrywka od poczatku rundy do konca");
        System.out.println("  " + YELLOW + BOLD + "2" + RESET + " - Pelna rozgrywka od dowolnego momentu (reczne wpisanie stolu)");
        System.out.println("  " + CYAN + BOLD + "3" + RESET + " - Jednorazowa analiza pojedynczego ruchu\n");

        int mode = 1;
        while (true) {
            String raw = readLine(BOLD + "Wybor (1-3): " + RESET);
            if (raw.equals("1") || raw.equals("2") || raw.equals("3")) {
                mode = Integer.parseInt(raw);
                break;
            }
            System.out.println(RED + "Wpisz 1, 2 lub 3." + RESET);
        }

        try {
            if (mode == 1) {
                State st = createInitialState();
                playFullGame(st);
            } else if (mode == 2) {
                State st = readState();
                playFullGame(st);
            } else {
                State st = readState();
                printState(st);
                List<Move> moves = legalMoves(st);
                if (moves.isEmpty()) {
                    System.out.println("\n" + YELLOW + "Brak legalnego ruchu. Gra jest zakonczona." + RESET);
                    showLoser(st);
                    return;
                }
                int aiPlayer = st.turn;
                System.out.println("\n" + DIM + "Analizuje " + moves.size() + " mozliwych ruchow..." + RESET);
                long start = System.currentTimeMillis();
                List<Result> results = analyse(st, aiPlayer);
                long elapsed = System.currentTimeMillis() - start;

                printRecommendations(results, elapsed);
            }
        } catch (Exception e) {
            System.out.println("\n" + RED + BOLD + "[!] Nie udalo sie przeanalizowac stanu: " + RESET + RED + e.getMessage() + RESET);
            System.out.println("Uruchom program ponownie i sprawdz wpisane dane.");
        }
    }

    static void showLoser(State st) {
        int max = -1;
        for (int p = 0; p < st.players; p++) max = Math.max(max, st.count(p));
        System.out.print("\n" + RED + BOLD + "KONIEC RUNDY! Najwiecej elementow maja (pozmywaja): " + RESET);
        boolean first = true;
        for (int p = 0; p < st.players; p++)
            if (st.count(p) == max) {
                if (!first) System.out.print(", ");
                System.out.print(BOLD + "Gracz " + (p + 1) + RESET);
                first = false;
            }
        System.out.println(RED + " (" + max + " szt.)." + RESET);
    }
}
