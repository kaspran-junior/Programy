import java.io.*;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.time.*;

class wydatek {
    double cena;
    String opis;
    LocalDate data;
    String kat;

    wydatek(double cena, String opis, LocalDate data, String kat){
        this.cena = cena;
        this.opis = opis;
        this.data = data;
        this.kat = kat;
    }
}
public class program11 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.GERMAN);
        File saldof = new File("saldo.txt");
        File expenses = new File("expenses.txt");
        File ustawienia = new File("ustawienia.txt");
        LocalDate dzis = LocalDate.now();


        while(true) {
            System.out.println("============ monitor wydtków ============\n" +
                    "1 - dodaj wydatek\n" +
                    "2 - wyświetl wydatki\n" +
                    "3 - reset i kalibracja\n" +
                    "4 - pokaż obecne saldo\n" +
                    "5 - dodaj wpływ\n" +
                    "6 - ustawienia\n" +
                    "7 - wyloguj się\n");

            int c = sc.nextInt();
            sc.nextLine();

            switch (c) {
                case 1:
                    addExpense(sc, expenses, saldof);
                    break;
                case 2:
                    showExpenses(expenses, sc);
                    break;
                case 3:
                    System.out.println("0 - zresetuj wszystko \n" +
                            "1 - ustaw początkowe saldo\n" +
                            "2 - wyjdź");
                    int e = sc.nextInt();
                    sc.nextLine();
                    switch (e) {
                        case 0:
                            try (FileWriter d = new FileWriter(expenses);FileWriter o = new FileWriter(saldof);FileWriter w = new FileWriter(ustawienia)) {
                                d.close();
                                o.close();
                                w.write("0.00;false");
                                w.close();
                                System.out.println("zresetowano");
                            } catch (IOException w) {
                                System.out.println("błąd resetu");
                            }
                            break;
                        case 1:
                            try (FileWriter q = new FileWriter(saldof)) {
                                double v = sc.nextDouble();
                                q.write(String.valueOf(v));
                            } catch (IOException w) {
                                System.out.println("błąd resetu");
                            }
                            break;
                        case 2:
                            continue;
                    }
                    break;
                case 4:
                    try (Scanner ffsc = new Scanner(saldof);) {
                        if(!ffsc.hasNextLine()){
                            System.out.println("saldo 0");
                            break;
                        }
                        String line = ffsc.nextLine().replace(",", ".");
                        double saldo = Double.parseDouble(line);
                        System.out.println("Saldo: " + saldo);
                    } catch (FileNotFoundException w) {
                        System.out.println("błąd odczytu pliku");
                    }
                    break;
                case 5:
                    addWplyw(sc, saldof, expenses);
                    break;
                case 6:
                    try(FileWriter we = new FileWriter(ustawienia);Scanner wq = new Scanner(ustawienia)){
                        System.out.println("             USTAWIENIA");
                        System.out.println("1. Zmiana hasła");
                        System.out.println("2. Pytanie o hasło");
                        System.out.println("3.Uwyrzytelnianie przy resecie");
                        System.out.println("0. wyjdź");

                        int ws = sc.nextInt();
                        String[] wd = wq.nextLine().split(";");

                        switch(ws){
                            case 1:
                                System.out.println("Podaj aktualne hasło");
                                String mn = sc.nextLine();
                                if(!mn.equals(wd[0])){
                                    break;
                                }
                                System.out.println("Podaj nowe hasło");
                                String xx = sc.nextLine();
                                System.out.println("Potwierdź nowe hasło");
                                String xz = sc.nextLine();
                                if(xx.equals(xz)){
                                    we.write(xx + ";" + wd[1] + ";" + wd[2]);
                                    break;
                                }else{
                                    System.out.println("Hasła nie zgadzają się");
                                    break;
                                }
                            case 2:
                                System.out.println("Podaj aktualne hasło");
                                String mns = sc.nextLine();
                                if(!mns.equals(wd[0])){
                                    break;
                                }
                                System.out.println("Czy pytać o hasło przy logowaniu");
                                System.out.println("0. Nie");
                                System.out.println("1. Tak");
                                String rwe = sc.nextLine();
                                if(rwe.equals("0")){
                                    we.write(wd[0] + ";" + wd[1] + ";" + wd[2]);
                                }
                        }
                    }catch (IOException r){
                        System.out.println("Błąd odczytu pliku");
                    }
                case 7:
                    sc.close();
                    System.exit(0);
            }
        }
    }
    public static String toSave(wydatek w){
        return w.opis + " | " + w.cena + "|" + w.data + "|" + w.kat + "\n";
    }

    private static void addWplyw(Scanner sc, File saldof, File expenses){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");

        try (FileWriter fw = new FileWriter(expenses, true)){
            System.out.println("podaj kowtę wpływu");
            double kwota = sc.nextDouble();
            sc.nextLine();

            System.out.println("podaj opis wplywu");
            String opis = sc.nextLine();

            System.out.println("podaj datę wpływu (dd.MM.yyyy)(ENTER jak dzisiejszą)");
            String data = sc.nextLine();
            LocalDate date;
            if (data.isEmpty()) {
                date = LocalDate.now();
            } else {
                try {
                    date = LocalDate.parse(data, formatter);
                } catch (Exception e) {
                    System.out.println("Zły format daty! Użyto dzisiejszej.");
                    date = LocalDate.now();
                }
            }
            wydatek ext = new wydatek(kwota, opis, date, "wpływ");
            try(Scanner scd = new Scanner(saldof)){
                double currentSaldo = 0;

                sc.nextLine();
                if(scd.hasNextLine()){
                    currentSaldo = Double.parseDouble(scd.nextLine().replace(',', '.'));
                }else {
                    currentSaldo = 0;
                }
                currentSaldo += ext.cena;
                try(FileWriter ffw = new FileWriter(saldof)) {
                    ffw.write(String.valueOf(currentSaldo));
                }catch (Exception e){
                    System.out.println("bład");
                }
            }
            fw.write(toSave(ext) + "\n");
            System.out.println("zapisano");
        } catch (IOException e) {
            System.out.println("błąd odczytu banych");
        }



    }


    private static void addExpense(Scanner sc, File expeses, File saldo) {

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");

        try (FileWriter fw = new FileWriter(expeses, true)){
            System.out.println("podaj kowtę wydatku");
            double kwota = sc.nextDouble();
            sc.nextLine();

            System.out.println("podaj opis wydatku");
            String opis = sc.nextLine();

            System.out.println("podaj datę wtdatku (dd.mm.yyyy)(ENTER jak dzisiejszą)");
            String data = sc.nextLine();
            LocalDate date;
            if (data.isEmpty()) {
                date = LocalDate.now();
            } else {
                try {
                    date = LocalDate.parse(data, formatter);
                } catch (Exception e) {
                    System.out.println("Zły format daty! Użyto dzisiejszej.");
                    date = LocalDate.now();
                }
            }
            wydatek ex = new wydatek(kwota, opis, date, "wyydatek");
            try(Scanner scd = new Scanner(saldo)){
                double currentSaldo = 0;

                sc.nextLine();
                if(scd.hasNextLine()){
                    currentSaldo = Double.parseDouble(scd.nextLine().replace(',', '.'));
                }else {
                    currentSaldo = 0;
                }
                currentSaldo -= ex.cena;
                try(FileWriter ffw = new FileWriter(saldo)) {
                    ffw.write(String.valueOf(currentSaldo));
                }catch (Exception e){
                    System.out.println("bład");
                }
            }
            fw.write(toSave(ex) + "\n");
            System.out.println("zapisano");
        } catch (IOException e) {
            System.out.println("błąd odczytu banych");
        }



    }
    public static void showExpenses(File f, Scanner sc){
        try (Scanner fsc = new Scanner(f)){
            while(fsc.hasNextLine()){
                String d = fsc.nextLine();
                System.out.println(d);
            }
        }catch (FileNotFoundException e){
            System.out.println("błąd zapisu danch");
        }
        System.out.println("kliknij ENTER aby wyjsć");
        sc.nextLine();
    }
}
