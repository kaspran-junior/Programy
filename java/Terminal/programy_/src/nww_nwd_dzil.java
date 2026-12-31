import java.util.Scanner;

public class nww_nwd_dzil {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        while(true){
            System.out.println("Obliczyć\n0 -> NWW\n1 -> NWD\n2 -> dzielniki");
            String a = sc.nextLine();
            if(!(a.equals("0")) && !(a.equals("1"))){
                System.out.println("zły wybór");
                System.exit(0);
            }
            if(a.equals("0")){
                nww(sc);
            }
            else{
                nwd(sc);
            }
        }
    }
    public static void nwd(Scanner sc){
        System.out.println("Podaj pierwszą liczbę");
        int l1 = sc.nextInt();
        System.out.println("Podaj drógą liczbę");
        int l2  = sc.nextInt();
        sc.nextLine();

        System.out.println("NWD = " + nwd_int(sc,l1,l2));
        return;
    }
    public static int nwd_int(Scanner sc, int l1, int l2){
        while(l2 != 0){
            int temp = l2;
            l2 = l1 % l2;
            l1 = temp;
        }
        return l1;
    }

    public static int nww_int(int l1,int l2,Scanner sc){
        return (l1*l2)/nwd_int(sc,l1,l2);
    }
    public static void nww(Scanner sc){
        System.out.println("Podaj pierwszą liczbę");
        int l1 = sc.nextInt();
        System.out.println("Podaj drugą liczbę");
        int l2  = sc.nextInt();
        sc.nextLine();
        int w = (l1*l2)/nwd_int(sc,l1,l2);
        System.out.println("NWW = " + w);
    }
    public static int  dziel(){
        return 2;
    }
}
