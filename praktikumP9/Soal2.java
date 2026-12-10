package PraktikumP9;

public class Soal2 {

    static class Bangun {
        protected double alas;
        protected double tinggi;

        public Bangun(double alas, double tinggi) {
            this.alas = alas;
            this.tinggi = tinggi;
        }
    }

    static class Segitiga extends Bangun {
        public Segitiga(double alas, double tinggi) {
            super(alas, tinggi);
        }

        public double hitungLuas() {
            return 0.5 * alas * tinggi;
        }
    }

    public static void main(String[] args) {
        Segitiga s = new Segitiga(10, 6);
        System.out.println("Alas   : " + 10);
        System.out.println("Tinggi : " + 6);
        System.out.println("Luas segitiga = " + s.hitungLuas());
    }
}
