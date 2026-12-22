// Import Scanner agar program bisa membaca masukan dari keyboard
import java.util.Scanner;

// Class Soal1ABS adalah program kasir sederhana Warung Kopi Bu Sari
public class Soal1ABS {
    // Harga satu gelas kopi sesuai soal adalah Rp5.000
    static final int HARGA_KOPI = 5000;
    // Harga satu gelas teh sesuai soal adalah Rp3.000
    static final int HARGA_TEH = 3000;
    // Batas total harga agar pembeli berhak mendapat diskon 10%
    static final int BATAS_DISKON = 50000;
    // Persentase diskon yang diberikan bila total harga mencapai batas
    static final double PERSEN_DISKON = 0.10;

    // Method main adalah titik awal program dijalankan
    public static void main(String[] args) {
        // Scanner dipakai untuk membaca jumlah kopi dan jumlah teh dari pengguna
        Scanner input = new Scanner(System.in);
        // Baca jumlah kopi dengan validasi agar tidak pernah negatif atau bukan angka
        int jumlahKopi = mintaJumlah(input, "Jumlah kopi");
        // Baca jumlah teh dengan validasi yang sama seperti jumlah kopi
        int jumlahTeh = mintaJumlah(input, "Jumlah teh");
        // Total harga dihitung dari harga satuan dikali jumlah gelas masing-masing
        int totalHarga = jumlahKopi * HARGA_KOPI + jumlahTeh * HARGA_TEH;
        // Diskon disiapkan bernilai nol sebagai bawaan bila total belum mencapai batas
        int diskon = 0;
        // Diskon 10% hanya diberikan bila total harga minimal Rp50.000
        if (totalHarga >= BATAS_DISKON) {
            // Diskon dihitung dari total harga lalu dibulatkan ke bawah ke rupiah penuh
            diskon = (int) (totalHarga * PERSEN_DISKON);
        // Penutup blok percabangan pemberian diskon
        }
        // Total bayar adalah total harga setelah dikurangi diskon
        int totalBayar = totalHarga - diskon;
        // Tampilkan total harga dengan format Rupiah tanpa pemisah ribuan
        System.out.printf("%-13s: Rp%d%n", "Total harga", totalHarga);
        // Tampilkan besarnya diskon yang didapat pembeli
        System.out.printf("%-13s: Rp%d%n", "Diskon", diskon);
        // Tampilkan jumlah uang yang harus dibayar pembeli
        System.out.printf("%-13s: Rp%d%n", "Total bayar", totalBayar);
        // Tutup Scanner agar sumber daya masukan dibebaskan kembali
        input.close();
    // Penutup method main
    }

    // Method bantuan untuk meminta satu jumlah gelas dan menolak masukan yang tidak sah
    static int mintaJumlah(Scanner input, String label) {
        // Perulangan tanpa henti sampai pengguna memasukkan angka yang benar
        while (true) {
            // Cetak label pertanyaan dengan lebar tetap agar titik dua sejajar
            System.out.printf("%-13s: ", label);
            // Periksa apakah aliran masukan masih menyisakan data sebelum dibaca
            if (!input.hasNext()) {
                // Cetak baris baru agar keluaran tidak menempel pada label pertanyaan
                System.out.println();
                // Kembalikan nol sebagai nilai bawaan saat masukan sudah habis
                return 0;
            // Penutup blok pemeriksaan ketersediaan masukan
            }
            // Periksa apakah masukan berikutnya berupa bilangan bulat
            if (input.hasNextInt()) {
                // Ambil bilangan bulat tersebut dari masukan
                int nilai = input.nextInt();
                // Jumlah gelas tidak boleh negatif, jadi nol atau lebih diterima
                if (nilai >= 0) {
                    // Kembalikan nilai yang sudah sah ke pemanggil method
                    return nilai;
                // Penutup blok pemeriksaan nilai yang tidak negatif
                }
            // Cabang lain dijalankan bila masukan bukan bilangan bulat
            } else {
                // Buang token yang bukan angka agar tidak menyumbat masukan berikutnya
                input.next();
            // Penutup blok pembuangan token yang bukan angka
            }
            // Beri tahu pengguna bahwa masukan sebelumnya tidak sah
            System.out.println("Masukkan angka bulat 0 atau lebih.");
        // Penutup perulangan permintaan masukan
        }
    // Penutup method mintaJumlah
    }
// Penutup class Soal1ABS
}
