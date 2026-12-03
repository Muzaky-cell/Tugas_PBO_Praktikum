package PraktikumP8;

import java.util.Scanner;

class Kasir {
    private double hargaBarang;
    private int jumlahBarang;
    private double diskon; // dalam persen

    // Constructor 1: hanya harga barang
    Kasir(double hargaBarang) {
        this.hargaBarang = hargaBarang;
        this.jumlahBarang = 1;
        this.diskon = 0;
    }

    // Constructor 2: harga barang dan jumlah barang
    Kasir(double hargaBarang, int jumlahBarang) {
        this.hargaBarang = hargaBarang;
        this.jumlahBarang = jumlahBarang;
        this.diskon = 0;
    }

    // Constructor 3: data lengkap (harga, jumlah, diskon)
    Kasir(double hargaBarang, int jumlahBarang, double diskon) {
        this.hargaBarang = hargaBarang;
        this.jumlahBarang = jumlahBarang;
        this.diskon = diskon;
    }

    double hitungTotal() {
        double subtotal = hargaBarang * jumlahBarang;
        double potongan = subtotal * diskon / 100;
        return subtotal - potongan;
    }

    void tampil() {
        System.out.println("Harga barang  : Rp" + hargaBarang);
        System.out.println("Jumlah barang : " + jumlahBarang);
        System.out.println("Diskon        : " + diskon + "%");
        System.out.println("Total bayar   : Rp" + hitungTotal());
    }
}

public class Soal4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== PROGRAM KASIR ===");
        System.out.println("Data yang diketahui:");
        System.out.println("1. Harga barang saja");
        System.out.println("2. Harga barang dan jumlah barang");
        System.out.println("3. Data lengkap (harga, jumlah, diskon)");
        System.out.print("Pilih (1-3): ");
        int pilihan = input.nextInt();

        System.out.print("Harga barang  : ");
        double harga = input.nextDouble();

        Kasir kasir;
        if (pilihan == 1) {
            kasir = new Kasir(harga);
        } else if (pilihan == 2) {
            System.out.print("Jumlah barang : ");
            int jumlah = input.nextInt();
            kasir = new Kasir(harga, jumlah);
        } else if (pilihan == 3) {
            System.out.print("Jumlah barang : ");
            int jumlah = input.nextInt();
            System.out.print("Diskon (%)    : ");
            double diskon = input.nextDouble();
            kasir = new Kasir(harga, jumlah, diskon);
        } else {
            System.out.println("Pilihan tidak valid.");
            input.close();
            return;
        }

        System.out.println();
        kasir.tampil();
        input.close();
    }
}
