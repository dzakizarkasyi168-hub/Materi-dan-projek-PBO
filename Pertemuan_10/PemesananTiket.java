
package Pertemuan_10;

import java.util.Scanner;
import java.text.NumberFormat;
import java.util.Locale;

public class PemesananTiket {

    static Scanner input = new Scanner(System.in);

    static NumberFormat rupiah =
            NumberFormat.getCurrencyInstance(Locale.forLanguageTag("id-ID"));

    // Membuat daftar objek wahana
    public static Wahana[] buatDaftarWahana() {
        return new Wahana[] {
            new RollerCoaster(),
            new Bianglala(),
            new RumahHantu(),
            new KoraKora()
        };
    }

    // Membaca input angka
    public static int bacaAngka(String pesan) {
        int angka;

        while (true) {
            System.out.print(pesan);

            if (input.hasNextInt()) {
                angka = input.nextInt();
                return angka;
            } else {
                System.out.println("Input harus berupa angka!");
                input.next();
            }
        }
    }

    // Menampilkan menu utama
    public static void tampilkanMenu() {
        System.out.println("\n=================================");
        System.out.println("       WAHANA THEME PARK");
        System.out.println("=================================");
        System.out.println("1. Pesan Tiket");
        System.out.println("2. Lihat Daftar Wahana");
        System.out.println("3. Keluar");
        System.out.println("=================================");
    }

    // Menampilkan daftar wahana
    public static void daftarWahana() {
        Wahana[] daftar = buatDaftarWahana();

        System.out.println("\n========== DAFTAR WAHANA ==========");

        for (int i = 0; i < daftar.length; i++) {
            System.out.print((i + 1) + ". ");
            tampilkanInfoWahana(daftar[i]);
        }
    }

    // Runtime Polymorphism
    public static void tampilkanInfoWahana(Wahana wahana) {
        wahana.tampilkanInfo();
    }

    // Method Overloading
    public static int hitungTotal(int harga, int jumlah) {
        return hitungTotal(harga, jumlah, 0);
    }

    public static int hitungTotal(
            int harga, int jumlah, int biayaTambahan) {

        return (harga + biayaTambahan) * jumlah;
    }

    // Menampilkan pilihan jenis tiket
    public static void tampilkanJenisTiket() {
        System.out.println("\n========== JENIS TIKET ==========");
        System.out.println("1. Reguler    : Tanpa biaya tambahan");
        System.out.println("2. Fast Track : Tambahan Rp20.000/tiket");
        System.out.println("3. VIP        : Tambahan Rp40.000/tiket");
        System.out.println("=================================");
    }

    // Proses pemesanan tiket
    public static void pesanTiket() {

        Wahana[] daftar = buatDaftarWahana();
        TiketWahana tiket = new TiketWahana();

        daftarWahana();

        int pilihan;

        do {
            pilihan = bacaAngka("\nPilih nomor wahana: ");

            if (pilihan < 1 || pilihan > daftar.length) {
                System.out.println("Pilihan wahana tidak tersedia!");
            }
        } while (pilihan < 1 || pilihan > daftar.length);

        tiket.setPilihanWahana(pilihan);

        // Memilih jenis tiket
        tampilkanJenisTiket();

        int jenis;

        do {
            jenis = bacaAngka("Pilih jenis tiket: ");

            if (jenis < 1 || jenis > 3) {
                System.out.println("Jenis tiket tidak tersedia!");
            }
        } while (jenis < 1 || jenis > 3);

        tiket.setJenisTiket(jenis);

        // Memasukkan jumlah tiket
        int jumlah;

        do {
            jumlah = bacaAngka("Masukkan jumlah tiket: ");

            if (jumlah <= 0) {
                System.out.println("Jumlah tiket harus lebih dari 0!");
            }
        } while (jumlah <= 0);

        tiket.setJumlahTiket(jumlah);

        // Mengambil data wahana
        Wahana wahana = daftar[tiket.getPilihanWahana() - 1];

        int hargaDasar = wahana.getHargaTiket();
        int biayaTambahan = tiket.getBiayaTambahan();

        // Menghitung total pembayaran
        int total = hitungTotal(
                hargaDasar,
                tiket.getJumlahTiket(),
                biayaTambahan
        );

        // Menampilkan ringkasan pembelian
        System.out.println("\n========== RINGKASAN PEMBELIAN ==========");
        System.out.println("Wahana          : " + wahana.getNamaWahana());
        System.out.println("Jenis Tiket     : " + tiket.getNamaJenisTiket());
        System.out.println("Jumlah Tiket    : " + tiket.getJumlahTiket());
        System.out.println("Harga Dasar     : " + rupiah.format(hargaDasar));
        System.out.println("Biaya Tambahan  : " + rupiah.format(biayaTambahan));
        System.out.println("-----------------------------------------");
        System.out.println("TOTAL BAYAR     : " + rupiah.format(total));
        System.out.println("=========================================");

        // Proses pembayaran
        int uangDibayar = 0;

        while (uangDibayar < total) {

            int kekurangan = total - uangDibayar;

            System.out.println("\nUang yang sudah dibayar : "
                    + rupiah.format(uangDibayar));

            System.out.println("Uang masih kurang       : "
                    + rupiah.format(kekurangan));

            int pembayaran = bacaAngka(
                    "Masukkan uang pembayaran: "
            );

            if (pembayaran <= 0) {
                System.out.println("Pembayaran harus lebih dari 0!");
            } else {
                uangDibayar += pembayaran;
            }
        }

        // Menghitung kembalian
        int kembalian = uangDibayar - total;

        System.out.println("\nPembayaran berhasil!");

        if (kembalian > 0) {
            System.out.println("Kembalian: " + rupiah.format(kembalian));
        } else {
            System.out.println("Uang pembayaran pas!");
        }

        // Mencetak struk
        tampilkanStruk(
                wahana,
                tiket,
                hargaDasar,
                biayaTambahan,
                total,
                uangDibayar,
                kembalian
        );
    }

    // Menampilkan struk pembelian
    public static void tampilkanStruk(
            Wahana wahana,
            TiketWahana tiket,
            int hargaDasar,
            int biayaTambahan,
            int total,
            int uangDibayar,
            int kembalian) {

        System.out.println("\n");
        System.out.println("=========================================");
        System.out.println("             STRUK PEMBELIAN");
        System.out.println("          WAHANA THEME PARK");
        System.out.println("=========================================");
        System.out.println("Nama Wahana    : " + wahana.getNamaWahana());
        System.out.println("Jenis Tiket    : " + tiket.getNamaJenisTiket());
        System.out.println("Jumlah Tiket   : " + tiket.getJumlahTiket());
        System.out.println("-----------------------------------------");
        System.out.println("Harga Dasar    : " + rupiah.format(hargaDasar));
        System.out.println("Biaya Tambahan : " + rupiah.format(biayaTambahan));
        System.out.println("Total Harga    : " + rupiah.format(total));
        System.out.println("-----------------------------------------");
        System.out.println("Uang Dibayar   : " + rupiah.format(uangDibayar));
        System.out.println("Kembalian      : " + rupiah.format(kembalian));
        System.out.println("=========================================");
        System.out.println("       TERIMA KASIH SUDAH BERKUNJUNG");
        System.out.println("=========================================");
    }

    // Program utama
    public static void main(String[] args) {

        int menu;

        do {
            tampilkanMenu();

            menu = bacaAngka("Pilih menu: ");

            switch (menu) {
                case 1:
                    pesanTiket();
                    break;

                case 2:
                    daftarWahana();
                    break;

                case 3:
                    System.out.println("\nTerima kasih sudah berkunjung!");
                    break;

                default:
                    System.out.println("\nPilihan menu tidak tersedia!");
            }

        } while (menu != 3);
    }
}
