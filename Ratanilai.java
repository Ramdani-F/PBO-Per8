package Pertemuan8;

    class Hasil {
    double rataRata;

    Hasil(double rataRata) {
        this.rataRata = rataRata;
    }
}

class Nilai {
    int[] data;

    Nilai(int[] data) {
        this.data = data;
    }

    Hasil hitungRataRata() {
        int jumlah = 0;
        for (int i = 0; i < data.length; i++) {
            jumlah = jumlah + data[i];
        }
        return new Hasil((double) jumlah / data.length);
    }
}

public class Ratanilai {
    public static void main(String[] args) {
        int[] angka = {80, 90, 70, 85, 75};

        Nilai nilai = new Nilai(angka);
        Hasil hasil = nilai.hitungRataRata();

        System.out.println("Rata-rata = " + hasil.rataRata);
    }
}