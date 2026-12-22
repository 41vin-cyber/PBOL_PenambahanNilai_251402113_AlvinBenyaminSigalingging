// Class Soal3ABS adalah program penghitung biaya parkir kampus milik Pak Joko
public class Soal3ABS {
    // Tarif jam pertama parkir motor adalah Rp3.000
    static final int TARIF_JAM_PERTAMA = 3000;
    // Tarif setiap jam berikutnya setelah jam pertama adalah Rp2.000
    static final int TARIF_JAM_BERIKUTNYA = 2000;
    // Biaya parkir maksimal dalam sehari agar tidak melebihi Rp15.000
    static final int BIAYA_MAKSIMAL = 15000;

    // Method main adalah titik awal program dijalankan
    public static void main(String[] args) {
        // Lama parkir tiga motor yang akan dihitung, yaitu 1 jam, 4 jam, dan 10 jam
        int[] lamaParkir = {1, 4, 10};
        // Siapkan penampung total pendapatan yang dimulai dari nol
        int totalPendapatan = 0;
        // Perulangan for memanggil method hitungBiaya berulang untuk setiap motor
        for (int i = 0; i < lamaParkir.length; i++) {
            // Hitung biaya motor ke-i lewat method hitungBiaya, bukan dengan menyalin rumus
            int biaya = hitungBiaya(lamaParkir[i]);
            // Tambahkan biaya motor ke-i ke total pendapatan Pak Joko
            totalPendapatan += biaya;
            // Susun label motor berisi nomor urut dan lama parkirnya
            String label = "Motor " + (i + 1) + " (" + lamaParkir[i] + " jam)";
            // Tampilkan biaya parkir motor tersebut dengan format Rupiah
            System.out.printf("%-17s: Rp%d%n", label, biaya);
        // Penutup perulangan for perhitungan tiap motor
        }
        // Tampilkan total pendapatan dari ketiga motor setelah perulangan selesai
        System.out.printf("%-17s: Rp%d%n", "Total pendapatan", totalPendapatan);
    // Penutup method main
    }

    // Method hitungBiaya mengembalikan biaya parkir berdasarkan lama parkir dalam jam
    static int hitungBiaya(int jam) {
        // Lama parkir nol atau negatif tidak masuk akal sehingga biayanya dianggap nol
        if (jam <= 0) {
            // Kembalikan nol untuk lama parkir yang tidak sah
            return 0;
        // Penutup blok pemeriksaan lama parkir yang tidak sah
        }
        // Jam pertama dikenai tarif penuh, sisanya dikenai tarif per jam berikutnya
        int biaya = TARIF_JAM_PERTAMA + (jam - 1) * TARIF_JAM_BERIKUTNYA;
        // Biaya tidak boleh melebihi batas maksimal harian
        if (biaya > BIAYA_MAKSIMAL) {
            // Kembalikan biaya maksimal saat hitungan melewati batas
            return BIAYA_MAKSIMAL;
        // Penutup blok pembatasan biaya maksimal
        }
        // Kembalikan biaya hasil perhitungan untuk lama parkir yang wajar
        return biaya;
    // Penutup method hitungBiaya
    }
// Penutup class Soal3ABS
}
