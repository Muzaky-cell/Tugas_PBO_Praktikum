package PraktikumP9;

public class Soal5 {

    static class Produk {
        protected String judul;
        protected String penulis;

        public Produk(String judul, String penulis) {
            this.judul = judul;
            this.penulis = penulis;
        }
    }

    static class Komik extends Produk {
        public Komik(String judul, String penulis) {
            super(judul, penulis);
        }

        public void getInfoProduk() {
            System.out.println("Komik : " + judul + " | Penulis: " + penulis);
        }
    }

    static class Games extends Produk {
        public Games(String judul, String penulis) {
            super(judul, penulis);
        }

        public void getInfoProduk() {
            System.out.println("Games : " + judul + " | Penulis: " + penulis);
        }
    }

    public static void main(String[] args) {
        Komik komik = new Komik("Naruto", "Masashi Kishimoto");
        Games games = new Games("Mobile Legends", "Moonton");

        komik.getInfoProduk();
        games.getInfoProduk();
    }
}
