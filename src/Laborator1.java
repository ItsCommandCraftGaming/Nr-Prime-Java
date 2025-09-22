import java.util.Random;
import java.util.Scanner;

public class Laborator1 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduceti un numar: ");
        int nr = sc.nextInt();
        sc.close();
        Random rnd = new Random();
        for (int i = 0; i < nr; ++i){
            System.out.println("Urmatorul nr:" + rnd.nextInt(255));
        }
        
    Laborator1 mihai = new Laborator1();

    }
}
