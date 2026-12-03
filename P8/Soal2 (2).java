package PraktikumP8;

import java.util.Scanner;

class Pangkat {
    private double basis;
    private int eksponen;

    Pangkat(double basis, int eksponen) {
        this.basis = basis;
        this.eksponen = eksponen;
    }

    double hitung() {
        double hasil = 1;
        int e = Math.abs(eksponen);
        for (int i = 1; i <= e; i++) {
            hasil *= basis;
        }
        // pangkat negatif = 1 / (basis ^ |eksponen|)
        return (eksponen < 0) ? 1 / hasil : hasil;
    }
}

public class Soal2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan bilangan pokok : ");
        double basis = input.nextDouble();
        System.out.print("Masukkan pangkat        : ");
        int eksponen = input.nextInt();

        Pangkat p = new Pangkat(basis, eksponen);
        System.out.println(basis + " ^ " + eksponen + " = " + p.hitung());
        input.close();
    }
}
