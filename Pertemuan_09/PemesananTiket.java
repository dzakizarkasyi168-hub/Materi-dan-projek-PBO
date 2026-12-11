
package Pertemuan_09;

import java.util.Scanner;

public class PemesananTiket {

    // ==========================================
    // PERTEMUAN 4 - FUNCTION VOID
    // ==========================================

    public static void tampilkanMenu() {
        System.out.println("\n================================");
        System.out.println("       WAHANA THEME PARK");
        System.out.println("================================");
        System.out.println("1. Pesan Tiket");
        System.out.println("2. Lihat Daftar Wahana");
        System.out.println("3. Keluar");
        System.out.println("================================");
    }

    // ==========================================
    // PERTEMUAN 8-9 - INHERITANCE
    // MEMBUAT DAFTAR OBJEK WAHANA
    // ==========================================

    public static Wahana[] buatDaftarWahana() {
        return new Wahana[] {
            new RollerCoaster(),
            new Bianglala(),
            new RumahHantu(),
            new KoraKora()
        };
    }

    // ==========================================
    // PERTEMUAN 6-9 - DAFTAR WAHANA
    // ==========================================

    public static void daftarWahana() {

        Wahana[] daftar = buatDaftarWahana();

        System.out.println("\n====== DAFTAR WAHANA ======");

        for (int i = 0; i < daftar.length; i++) {
            System.out.print((i + 1) + ". ");

            // Memanggil method hasil overriding
            daftar[i].tampilkanInfo();
        }

        System.out.println("===========================");
    }

    // ==========================================
    // PERTEMUAN 4 - FUNCTION RETURNING VALUE
    // ==========================================

    public static String namaWahana(int pilihan) {

        Wahana[] daftar = buatDaftarWahana();

        if (pilihan >= 1 && pilihan <= daftar.length) {
            return daftar[pilihan - 1].getNamaWahana();
        } else {
            return "Wahana Tidak Dikenal";
        }
    }

    // ==========================================
    // PERTEMUAN 4 - FUNCTION DENGAN PARAMETER
    // ==========================================

    public static int hitungTotal(int harga, int jumlah) {

        int total = harga * jumlah;

        return total;
    }

    // ==========================================
    // PERTEMUAN 4 - FUNCTION VOID DENGAN PARAMETER
    // ==========================================

    public static void tampilkanDetail(
            String nama, int harga, int jumlah, int total) {

        System.out.println("\n====== DETAIL PEMESANAN ======");
        System.out.println("Wahana          : " + nama);
        System.out.println("Harga Tiket     : Rp" + harga);
        System.out.println("Jumlah Tiket    : " + jumlah);
        System.out.println("------------------------------");
        System.out.println("Total Pembayaran: Rp" + total);
        System.out.println("==============================");
        System.out.println("Terima kasih telah memesan!");
    }

    // ==========================================
    // PERTEMUAN 6-9 - PROSES PEMESANAN
    // ==========================================

    public static void pesanTiket(Scanner input) {

        // Object Creation
        TiketWahana pesanan = new TiketWahana();

        Wahana[] daftar = buatDaftarWahana();

        daftarWahana();

        System.out.print("Pilih wahana: ");
        int pilihan = input.nextInt();

        if (pilihan < 1 || pilihan > daftar.length) {
            System.out.println("Pilihan wahana tidak tersedia!");
            return;
        }

        // Setter dan Getter
        pesanan.setPilihanWahana(pilihan);
        pilihan = pesanan.getPilihanWahana();

        // Mengambil objek wahana yang dipilih
        Wahana wahanaDipilih = daftar[pilihan - 1];

        // Mengambil harga dari objek wahana
        int harga = wahanaDipilih.getHargaTiket();

        System.out.print("Jumlah tiket: ");
        int jumlah = input.nextInt();

        // Setter dan Getter
        pesanan.setJumlahTiket(jumlah);
        jumlah = pesanan.getJumlahTiket();

        if (jumlah > 0) {

            String nama = namaWahana(pilihan);

            int total = hitungTotal(harga, jumlah);

            tampilkanDetail(nama, harga, jumlah, total);

        } else {
            System.out.println("Jumlah tiket harus lebih dari 0!");
        }
    }

    // ==========================================
    // PERTEMUAN 7 - MEMORY MANAGEMENT
    // ==========================================

    /*
       A. TYPICAL CALLING SEQUENCE

       main()
          |
          v
       pesanTiket()
          |
          v
       daftarWahana()
          |
          v
       namaWahana()
          |
          v
       hitungTotal()
          |
          v
       tampilkanDetail()
    */

    /*
       B. SIMPLE VARIABLES

       int pilihan;
       int harga;
       int jumlah;
       int total;
    */

    /*
       C. REFERENCE VARIABLES

       Scanner input;
       TiketWahana pesanan;
       Wahana[] daftar;
       Wahana wahanaDipilih;

       Objek dibuat menggunakan keyword new.
    */

    // ==========================================
    // PERTEMUAN 6-9 - MAIN METHOD
    // ==========================================

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int menu;

        do {

            tampilkanMenu();

            System.out.print("Pilih menu: ");
            menu = input.nextInt();

            switch (menu) {

                case 1:
                    pesanTiket(input);
                    break;

                case 2:
                    daftarWahana();
                    break;

                case 3:
                    System.out.println(
                        "Terima kasih telah berkunjung!"
                    );
                    break;

                default:
                    System.out.println("Menu tidak tersedia!");
            }

        } while (menu != 3);

        input.close();
    }
}
