# Pertemuan 11 - Exception Handling Java

**Materi:** Exception Handling  
**Bahasa:** Java

Folder ini berisi jawaban lima soal latihan Exception Handling.

## Daftar isi

1. [Soal 1 - Tebak Output (`try`, `catch`, `finally`)](#soal-1--tebak-output-try-catch-finally)
2. [Soal 2 - Identifikasi Jenis Exception](#soal-2--identifikasi-jenis-exception)
3. [Soal 3 - Cari dan Perbaiki Bug](#soal-3--cari-dan-perbaiki-bug-debugging)
4. [Soal 4 - Penggunaan `throw` dan `throws`](#soal-4--penggunaan-throw-dan-throws)
5. [Soal 5 - Multi-catch, Loop, dan `finally`](#soal-5--multi-catch-loop-dan-finally)

---

## Soal 1 - Tebak Output (`try`, `catch`, `finally`)

**Jawaban output:**

```text
A
C
D
E
```

**Penjelasan:**

- `A` tercetak karena merupakan perintah pertama di dalam blok `try`.
- `angka` memiliki tiga elemen dengan indeks `0`, `1`, dan `2`. Akses `angka[3]` menyebabkan `ArrayIndexOutOfBoundsException`.
- Karena exception terjadi sebelum perintah mencetak `B`, maka `B` tidak tercetak.
- Exception ditangani oleh blok `catch`, sehingga `C` tercetak.
- Blok `finally` tetap dijalankan, sehingga `D` tercetak.
- Setelah blok `try-catch-finally` selesai, program melanjutkan perintah berikutnya dan mencetak `E`.

**Kesimpulan:** Baris `B` tidak tercetak karena program mengalami exception saat mengakses indeks array yang tidak tersedia.

File kode: `Soal1.java`

---

## Soal 2 - Identifikasi Jenis Exception

1. `int hasil = 15 / 0;`  
   **Jawaban:** `ArithmeticException`  
   **Alasan:** Operasi pembagian bilangan bulat tidak boleh dilakukan dengan pembagi nol.

2. `String nama = null; System.out.println(nama.length());`  
   **Jawaban:** `NullPointerException`  
   **Alasan:** Method `length()` dipanggil pada variabel `nama` yang bernilai `null`.

3. `int nilai = Integer.parseInt("sepuluh");`  
   **Jawaban:** `NumberFormatException`  
   **Alasan:** Teks `"sepuluh"` bukan representasi angka bulat yang dapat diubah oleh `Integer.parseInt()`.

4. `int[] data = {1, 2}; System.out.println(data[5]);`  
   **Jawaban:** `ArrayIndexOutOfBoundsException`  
   **Alasan:** Array hanya memiliki indeks `0` dan `1`, sedangkan program mencoba mengakses indeks `5`.

File kode: `Soal2.java`

---

## Soal 3 - Cari dan Perbaiki Bug (Debugging)

**Dua kesalahan pada kode awal:**

1. **Urutan blok `catch` salah.**  
   `catch (Exception e)` diletakkan sebelum `catch (InputMismatchException e)`. Karena `InputMismatchException` merupakan turunan dari `Exception`, blok `catch` yang lebih spesifik tidak dapat diletakkan setelah blok yang lebih umum. Akibatnya, terjadi kesalahan kompilasi (*unreachable catch block*).

2. **Input yang salah tidak dibuang dari `Scanner`.**  
   Jika pengguna memasukkan teks, `nextInt()` melempar `InputMismatchException`. Jika token yang salah tidak dibuang, perulangan akan membaca token yang sama lagi dan terus menghasilkan error.

**Perbaikan:**

- Letakkan `catch (InputMismatchException e)` sebelum `catch (Exception e)`.
- Tambahkan `sc.next()` pada blok `catch` pertama untuk membuang token input yang salah.
- Setelah input angka berhasil dibaca, tampilkan umur dan hentikan perulangan dengan `break`.

Kode lengkap hasil perbaikan terdapat pada `Soal3.java`.

---

## Soal 4 - Penggunaan `throw` dan `throws`

Method yang dibuat:

```java
public static void tarikSaldo(int saldo, int jumlah) throws Exception {
    if (jumlah <= 0) {
        throw new Exception("Jumlah penarikan harus lebih dari 0");
    }

    if (jumlah > saldo) {
        throw new Exception("Saldo tidak mencukupi");
    }

    System.out.println("Penarikan berhasil. Sisa saldo: " + (saldo - jumlah));
}
```

**Penjelasan:**

- `throws Exception` pada deklarasi method menyatakan bahwa method dapat melempar exception kepada pemanggilnya.
- `throw new Exception(...)` digunakan untuk melempar exception ketika jumlah penarikan tidak valid atau saldo tidak mencukupi.
- Pemanggilan method dilakukan di dalam blok `try-catch`.
- `e.getMessage()` digunakan untuk menampilkan pesan error.

**Contoh pengujian:** saldo `50000` dan jumlah penarikan `100000` akan menghasilkan pesan:

```text
Error: Saldo tidak mencukupi
```

File kode lengkap: `Soal4.java`

---

## Soal 5 - Praktik Ngoding (Multi-catch + Loop + `finally`)

Program meminta dua bilangan bulat `a` dan `b`, kemudian menghitung `a / b`.

**Penanganan exception:**

- `InputMismatchException`: terjadi jika pengguna memasukkan nilai yang bukan bilangan bulat.
- `ArithmeticException`: terjadi jika pengguna memasukkan `0` sebagai pembagi.
- Multi-catch (`catch (InputMismatchException | ArithmeticException e)`) digunakan untuk menangani kedua jenis exception tersebut.
- `while (true)` membuat program meminta input kembali sampai pembagian berhasil.
- `finally` mencetak `--- Proses pengecekan selesai ---` pada setiap percobaan, baik berhasil maupun mengalami exception.

**Contoh pengujian:**

Jika pengguna memasukkan `a = 10` dan `b = 2`, hasilnya:

```text
Hasil pembagian: 5
--- Proses pengecekan selesai ---
```

Jika pengguna memasukkan `b = 0`, program menampilkan pesan bahwa pembagian dengan nol tidak dapat dilakukan, lalu meminta input kembali.

File kode lengkap: `Soal5.java`

---

## Cara Menjalankan Program

Pastikan Java JDK sudah terpasang. Buka terminal pada folder ini, lalu jalankan salah satu contoh berikut:

```bash
javac Soal1.java
java Soal1
```

Untuk menjalankan soal lainnya, ganti `Soal1` dengan `Soal2`, `Soal3`, `Soal4`, atau `Soal5`.

**Catatan:** Setiap file merupakan program terpisah dan dapat dikompilasi sendiri.
