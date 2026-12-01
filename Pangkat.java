package Pertemuan8;

import java.util.Scanner;

public class Pangkat {
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan bilangan: ");
        int bilangan = input.nextInt();
        System.out.print("Masukkan pangkat: ");
        int pangkat = input.nextInt();

        long hasil = 1;
        for (int i = 1; i <= pangkat; i++) {
            hasil = hasil * bilangan;
        }

        System.out.println(bilangan + " pangkat " + pangkat + " = " + hasil);
    }

}

