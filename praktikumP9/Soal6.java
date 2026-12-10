package PraktikumP9;

public class Soal6 {

    static class Produk {
        protected String judul;
        protected String penulis;

        public Produk(String judul, String penulis) {
            this.judul = judul;
            this.penulis = penulis;
        }

        public void getInfoProduk() {
            System.out.println("Judul   : " + judul);
            System.out.println("Penulis : " + penulis);
        }
    }

    static class Komik extends Produk {
        private int jumlahHalaman;

        public Komik(int jumlahHalaman, String judul, String penulis) {
            super(judul, penulis);
            this.jumlahHalaman = jumlahHalaman;
        }

        @Override
        public void getInfoProduk() {
            System.out.println("== Komik ==");
            super.getInfoProduk();
            System.out.println("Jumlah halaman : " + jumlahHalaman);
        }
    }

    static class Games extends Produk {
        private int waktuMain;

        public Games(int waktuMain, String judul, String penulis) {
            super(judul, penulis);
            this.waktuMain = waktuMain;
        }

        @Override
        public void getInfoProduk() {
            System.out.println("== Games ==");
            super.getInfoProduk();
            System.out.println("Waktu main     : " + waktuMain + " jam");
        }
    }

    public static void main(String[] args) {
        Komik komik = new Komik(200, "Naruto", "Masashi Kishimoto");
        Games games = new Games(50, "Mobile Legends", "Moonton");

        komik.getInfoProduk();
        System.out.println();
        games.getInfoProduk();
    }
}
