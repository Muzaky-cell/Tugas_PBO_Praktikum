package PraktikumP8;

import java.util.Scanner;

// Objek yang akan dijadikan nilai kembali
class HasilRataRata {
    private double rataRata;
    private int banyakData;

    HasilRataRata(double rataRata, int banyakData) {
        this.rataRata = rataRata;
        this.banyakData = banyakData;
    }

    void tampil() {
        System.out.println("Banyak data : " + banyakData);
        System.out.println("Rata-rata   : " + rataRata);
    }
}

class DataNilai {
    private double[] nilai;

    // Sejumlah nilai dikirim lewat constructor
    DataNilai(double[] nilai) {
        this.nilai = nilai;
    }

    // Nilai kembali berupa objek (HasilRataRata)
    HasilRataRata hitungRataRata() {
        double total = 0;
        for (double n : nilai) {
            total += n;
        }
        return new HasilRataRata(total / nilai.length, nilai.length);
    }
}

public class Soal6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Banyak nilai: ");
        int n = input.nextInt();

        if (n <= 0) {
            System.out.println("Banyak nilai harus lebih dari 0.");
            input.close();
            return;
        }

        double[] data = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Nilai ke-" + (i + 1) + " : ");
            data[i] = input.nextDouble();
        }

        DataNilai dn = new DataNilai(data);
        HasilRataRata hasil = dn.hitungRataRata(); // objek dikembalikan oleh method
        System.out.println();
        hasil.tampil();
        input.close();
    }
}
