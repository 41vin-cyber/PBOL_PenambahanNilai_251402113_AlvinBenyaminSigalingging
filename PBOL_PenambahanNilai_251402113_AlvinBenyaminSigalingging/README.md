# PBOL_PenambahanNilai_251402113_AlvinBenyaminSigalingging

Tugas penambahan nilai Praktikum Pemrograman Berorientasi Objek Lanjutan.

- NIM: 251402113
- Nama: Alvin Benyamin Sigalingging

## Isi

| File | Soal |
|------|------|
| `src/Soal1.java` | Kasir Warung Kopi Bu Sari (variabel, input, aritmatika, if-else) |
| `src/Soal2.java` | Nilai kuis Andi (array, perulangan for, if-else) |
| `src/Soal3.java` | Parkir kampus (method, parameter dan return, if-else) |

## Cara menjalankan

Butuh JDK 21 (atau versi lebih baru).

```bash
# compile semua file ke folder out
javac -d out src/*.java

# jalankan tiap soal
java -cp out Soal1
java -cp out Soal2
java -cp out Soal3
```

Soal 1 meminta masukan jumlah kopi dan jumlah teh. Contoh: `8` dan `4`
menghasilkan total harga Rp52000, diskon Rp5200, total bayar Rp46800.

## Catatan

- Folder `docs/` berisi dokumen soal dan tidak ikut di-commit (lihat `.gitignore`).
- Setiap baris kode diberi komentar logika di atasnya.
