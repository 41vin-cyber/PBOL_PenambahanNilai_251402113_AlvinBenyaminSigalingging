// Import Locale agar pemisah desimal keluaran tidak bergantung pengaturan bahasa komputer
import java.util.Locale;

// Class Soal2ABS adalah program yang menghitung nilai kuis Andi
public class Soal2ABS {
    // Method main adalah titik awal program dijalankan
    public static void main(String[] args) {
        // Simpan kelima nilai kuis Andi ke dalam sebuah array sesuai soal
        int[] nilaiKuis = {70, 85, 90, 60, 75};
        // Siapkan penampung total nilai yang dimulai dari nol
        int total = 0;
        // Nilai tertinggi diinisialisasi dengan elemen pertama array sebagai pembanding awal
        int tertinggi = nilaiKuis[0];
        // Nilai terendah diinisialisasi dengan elemen pertama array sebagai pembanding awal
        int terendah = nilaiKuis[0];
        // Perulangan for dipakai untuk mengunjungi setiap elemen array satu per satu
        for (int i = 0; i < nilaiKuis.length; i++) {
            // Tambahkan nilai kuis ke-i ke dalam total agar semua nilai terjumlah
            total += nilaiKuis[i];
            // Perbarui nilai tertinggi bila nilai kuis ke-i lebih besar dari yang tercatat
            if (nilaiKuis[i] > tertinggi) {
                // Simpan nilai kuis ke-i sebagai nilai tertinggi yang baru
                tertinggi = nilaiKuis[i];
            // Penutup blok pemeriksaan nilai tertinggi
            }
            // Perbarui nilai terendah bila nilai kuis ke-i lebih kecil dari yang tercatat
            if (nilaiKuis[i] < terendah) {
                // Simpan nilai kuis ke-i sebagai nilai terendah yang baru
                terendah = nilaiKuis[i];
            // Penutup blok pemeriksaan nilai terendah
            }
        // Penutup perulangan for penelusuran array
        }
        // Rata-rata dihitung dari total dibagi banyaknya nilai, dibagi sebagai pecahan agar tidak terpotong
        double rataRata = (double) total / nilaiKuis.length;
        // Status kelulusan disiapkan sebagai teks yang nanti dipilih lewat percabangan
        String status;
        // Andi dinyatakan lulus bila rata-ratanya minimal 70
        if (rataRata >= 70) {
            // Isi status dengan Lulus saat rata-rata memenuhi syarat
            status = "Lulus";
        // Cabang lain dijalankan bila rata-rata belum mencapai 70
        } else {
            // Isi status dengan Remedial saat rata-rata belum memenuhi syarat
            status = "Remedial";
        // Penutup blok percabangan penentuan status
        }
        // Tampilkan rata-rata dengan satu angka di belakang titik desimal
        System.out.printf(Locale.ROOT, "%-15s: %.1f%n", "Rata-rata", rataRata);
        // Tampilkan nilai tertinggi dari kelima kuis
        System.out.printf(Locale.ROOT, "%-15s: %d%n", "Nilai tertinggi", tertinggi);
        // Tampilkan nilai terendah dari kelima kuis
        System.out.printf(Locale.ROOT, "%-15s: %d%n", "Nilai terendah", terendah);
        // Tampilkan status kelulusan Andi
        System.out.printf(Locale.ROOT, "%-15s: %s%n", "Status", status);
    // Penutup method main
    }
// Penutup class Soal2ABS
}
