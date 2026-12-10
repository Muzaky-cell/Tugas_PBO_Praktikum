package PraktikumP9;

public class Soal1 {

    static class Hewan {
        public void macamHewan() {
            System.out.println("Macam-macam hewan:");
            System.out.println("- hewan berkaki dua");
            System.out.println("- hewan berkaki enam");
            System.out.println("- hewan berkaki empat");
            System.out.println("- hewan berkaki delapan");
        }

        public void contohHewan() {
            System.out.println("Contoh hewan:");
        }
    }

    static class KakiDua extends Hewan {
        public void contoh() {
            System.out.println("- hewan berkaki dua: kangguru, ayam, bebek, dll");
        }
    }

    static class KakiEnam extends Hewan {
        public void contoh() {
            System.out.println("- hewan berkaki enam: capung, nyamuk, kupu-kupu, dll");
        }
    }

    static class KakiEmpat extends Hewan {
        public void contoh() {
            System.out.println("- hewan berkaki empat: kucing, anjing, kuda, dll");
        }
    }

    static class KakiDelapan extends Hewan {
        public void contoh() {
            System.out.println("- hewan berkaki delapan: kepiting, belalang, laba-laba, dll");
        }
    }

    public static void main(String[] args) {
        KakiDua dua = new KakiDua();
        KakiEnam enam = new KakiEnam();
        KakiEmpat empat = new KakiEmpat();
        KakiDelapan delapan = new KakiDelapan();

        dua.macamHewan();
        dua.contohHewan();
        dua.contoh();
        enam.contoh();
        empat.contoh();
        delapan.contoh();
    }
}
