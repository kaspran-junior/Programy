import java.util.Random;
import java.util.Scanner;

public class program5 {
    public static void main(String[] args){
        Scanner scn = new Scanner(System.in);

        Random rnd = new Random();

        System.out.println("wylosowano liczbę od 1 do 100\n sprobój ją odgadnąć");
        int sysNum  = rnd.nextInt(101)+1;
        int p = 1;
        while (true){
            int userNum = scn.nextInt();
            if (userNum == sysNum){
                System.out.println("to prawidłowa licba\nudało ci się za " + p + " razem");
                break;
            }
            else{
                p +=1;
                System.out.println("to nie ta liczba");
                if (userNum > sysNum){
                    System.out.println("wylosowana liczba jest mniejsza");
                }
                else{
                    System.out.println("wylosowana liczba jest większa");
                }
            }
        }
    }
}


