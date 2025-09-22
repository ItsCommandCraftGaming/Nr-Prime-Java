import java.util.Random;
import java.util.Scanner;

public class ex1 {
    public static void main(String[] args) {
        ex5();
    }

    public static void ex2(){

        Scanner sc = new Scanner(System.in);
        
        System.out.println("Introdu primul nr: ");
        int nr1 = sc.nextInt();
        
        System.out.println("Introdu al doilea nr: ");
        int nr2 = sc.nextInt();

        sc.close();

        System.out.println("Produsul este: " + nr1 * nr2);
        System.out.println("Suma este: " + nr1 + nr2);

        System.out.println("Catul: "+nr1/nr2+", si restul: "+nr1%nr2);

        Random rnd = new Random();
        
        int rndTmp=rnd.nextInt(255);
        System.out.println("Primul nr inmultit cu "+rndTmp+" este :"+rndTmp*nr1);
        
        rndTmp=rnd.nextInt(255);
        System.out.println("Primul nr inmultit cu "+rndTmp+" este :"+rndTmp*nr2);
    
    
    }

    public static void ex3(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Introdu un nr de 4 cifre: ");
        int nr = sc.nextInt();

        System.out.println("Alege un nr din meniul de mai jos: \n1. Afisare paritate ultima cifra \n2. Afisare paritate prima cifra \n3. Afisare suma cifrelor");
        int meniu = sc.nextInt();

        sc.close();
        
        int ultima = nr%10;
        int prima = nr/1000%10;

        switch (meniu) {
            case 1:
                if (ultima%2==0){
                    System.out.println("Ultima cifra este para");
                }
                else System.out.println("Ultima cifra este impara");
                break;

            case 2:
                if (prima%2==0){
                    System.out.println("Prima cifra este para");
                }
                else System.out.println("Prima cifra este impara");
                break;

            case 3:
                int aux,c,s=0;
                aux=nr;
                while (aux!=0){
                    c=aux%10;
                    s=s+c;
                    aux=aux/10;
                }
        
                System.out.println("Suma cifrelor este: "+s);
                break;

            default:
                throw new AssertionError();
        }
    }

    public static void ex4(){
        Scanner sc = new Scanner(System.in);
        System.out.println("nr: ");
        double nr = sc.nextDouble();
        sc.close();

        System.out.println("sin(nr)= "+Math.sin(nr)+"\ncos(nr)= "+Math.cos(nr)+"\nradical(nr)"+Math.sqrt(nr));
    }

    public static void ex5(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Interval: ");
        int nr = sc.nextInt();
        sc.close();

        for (int i=2;i<nr;i++){
            boolean prim=true;
            for (int t=2;t<i/2;t++){
                if (i%t==0) {
                    prim=false;
                    break;
                }
                
            }
            if (prim) System.out.print(i+", ");
        }

    }
}
