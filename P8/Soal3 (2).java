package PraktikumP8;

import java.util.Scanner;

class Biner {
    private int bilangan;

    Biner(int bilangan) {
        this.bilangan = bilangan;
    }

    String konversi() {
        if (bilangan == 0) {
            return "0";
        }
        int sisa = bilangan;
        StringBuilder hasil = new StringBuilder();
        while (sisa > 0) {
            hasil.insert(0, sisa % 2);
            sisa /= 2;
        }
        return hasil.toString();
    }
}

public class Soal3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan bilangan bulat (>= 0): ");
        int n = input.nextInt();

        if (n < 0) {
            System.out.println("Bilangan tidak boleh negatif.");
        } else {
            Biner b = new Biner(n);
            System.out.println("Biner dari " + n + " adalah " + b.konversi());
        }
        input.close();
    }
}
