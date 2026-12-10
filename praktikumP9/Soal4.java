package PraktikumP9;

public class Soal4 {

    static class Hewan {
        protected String nama;

        public Hewan(String nama) {
            this.nama = nama;
        }

        public void makan() {
            System.out.println(nama + " sedang makan");
        }
    }

    static class Kucing extends Hewan {
        public Kucing(String nama) {
            super(nama);
        }

        public String display() {
            return nama;
        }
    }

    public static void main(String[] args) {
        Kucing kucing = new Kucing("Kucing Oren");
        System.out.println("Nama hewan: " + kucing.display());
        kucing.makan();
    }
}
