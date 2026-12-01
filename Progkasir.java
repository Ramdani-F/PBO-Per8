package Pertemuan8;

import java.util.Scanner;


class Barang {
    double harga;
    int jumlah;
    double diskon;

    // Hanya harga barang
    Barang(double harga) {
        this.harga = harga;
        this.jumlah = 1;
        this.diskon = 0;
    }

    // Harga barang dan jumlah barang
    Barang(double harga, int jumlah) {
        this.harga = harga;
        this.jumlah = jumlah;
        this.diskon = 0;
    }

    // Harga barang, jumlah barang, dan diskon
    Barang(double harga, int jumlah, double diskon) {
        this.harga = harga;
        this.jumlah = jumlah;
        this.diskon = diskon;
    }

    double hitungTotal() {
        double total = harga * jumlah;
        return total - (total * diskon / 100);
    }
}

public class Progkasir {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Harga barang  : ");
        double harga = input.nextDouble();
        System.out.print("Jumlah barang : ");
        int jumlah = input.nextInt();
        System.out.print("Diskon (%)    : ");
        double diskon = input.nextDouble();

        // Memanggil ketiga constructor
        Barang b1 = new Barang(harga);
        Barang b2 = new Barang(harga, jumlah);
        Barang b3 = new Barang(harga, jumlah, diskon);

        System.out.println("Total (harga saja)             : " + b1.hitungTotal());
        System.out.println("Total (harga + jumlah)         : " + b2.hitungTotal());
        System.out.println("Total (harga + jumlah + diskon): " + b3.hitungTotal());
    }
}    

