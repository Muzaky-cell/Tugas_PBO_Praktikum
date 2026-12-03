package PraktikumP8;

class PersegiPanjang {
    private double panjang;
    private double lebar;

    PersegiPanjang(double panjang, double lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }

    double luas() {
        return panjang * lebar;
    }

    // Objek sebagai parameter: persegi panjang dalam (putih) dikirim sebagai objek
    double luasHitam(PersegiPanjang dalam) {
        return this.luas() - dalam.luas();
    }
}

public class Soal5 {
    public static void main(String[] args) {
        PersegiPanjang luar = new PersegiPanjang(10, 5);  // bidang besar
        PersegiPanjang dalam = new PersegiPanjang(8, 4);  // bidang putih

        System.out.println("Luas bidang besar : " + luar.luas());
        System.out.println("Luas bidang putih : " + dalam.luas());
        System.out.println("Luas bidang hitam : " + luar.luasHitam(dalam));
    }
}
