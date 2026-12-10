package PraktikumP9;

public class Soal3 {

    static class Kubus {
        private double sisi;

        public Kubus(double sisi) {
            this.sisi = sisi;
        }

        public double getSisi() {
            return sisi;
        }

        public void setSisi(double sisi) {
            this.sisi = sisi;
        }

        public double hitungVolume() {
            return sisi * sisi * sisi;
        }
    }

    public static void main(String[] args) {
        Kubus k = new Kubus(5);
        System.out.println("Sisi kubus   : " + k.getSisi());
        System.out.println("Volume kubus = " + k.hitungVolume());
    }
}
