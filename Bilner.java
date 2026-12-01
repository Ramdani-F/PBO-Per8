package Pertemuan8;

import java.util.Scanner;

public class Bilner {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan bilangan bulat: ");
        int n = input.nextInt();

        String biner = "";
        int sisa = n;
        while (sisa > 0) {
            biner = (sisa % 2) + biner;
            sisa = sisa / 2;
        }
        if (n == 0) {
            biner = "0";
        }

        System.out.println(n + " dalam biner = " + biner);
    }    
}
