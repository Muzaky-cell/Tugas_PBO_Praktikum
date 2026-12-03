package PraktikumP8;

class Barisan {
    // Array adalah tipe referensi: yang dikirim adalah alamatnya (pass-by-reference),
    // sehingga perubahan di dalam method ikut mengubah array aslinya.
    void isi(int[] data) {
        data[0] = 6;
        for (int i = 1; i < data.length; i++) {
            data[i] = data[i - 1] * 2;
        }
    }

    void tampilkan(int[] data) {
        System.out.print("{");
        for (int i = 0; i < data.length; i++) {
            System.out.print(data[i]);
            if (i < data.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("}");
    }
}

public class Soal7 {
    public static void main(String[] args) {
        int[] deret = new int[5];
        Barisan b = new Barisan();

        b.isi(deret);        // deret terisi lewat referensi
        b.tampilkan(deret);  // hasil: {6, 12, 24, 48, 96}
    }
}
