package Pertemuan8;

 class Persegi {
    int panjang;
    int lebar;

    Persegi(int panjang, int lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }

    int luas() {
        return panjang * lebar;
    }
}

public class Luasbidang {

    static int luasHitam(Persegi luar, Persegi putih) {
        return luar.luas() - putih.luas();
    }

    public static void main(String[] args) {
        Persegi luar = new Persegi(10, 5);
        Persegi putih = new Persegi(8, 4);

        System.out.println("Luas bidang hitam = " + luasHitam(luar, putih));
    }
}   

