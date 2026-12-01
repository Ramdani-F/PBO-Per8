package Pertemuan8;
import java.util.Scanner;

public class fakto {


    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan bilangan Faktorial: ");
        int n = input.nextInt();

        long faktorial = 1;
        for (int i = 1; i <= n; i++) {
            faktorial = faktorial * i;
        }

        System.out.println(n + "! = " + faktorial);
    }
}
    

