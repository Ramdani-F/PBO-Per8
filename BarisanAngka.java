package Pertemuan8;

    class Barisan {
    int[] data = {6, 12, 24, 48, 96};
}

public class BarisanAngka {


    // Objek dikirim sebagai referensi (pass-by-reference)
    static void tampilkan(Barisan b) {
        for (int i = 0; i < b.data.length; i++) {
            System.out.print(b.data[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Barisan barisan = new Barisan();
        tampilkan(barisan);
    }
}