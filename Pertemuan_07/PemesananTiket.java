
package Pertemuan_07;

import java.util.Scanner;

public class PemesananTiket {

    // ==========================================
    // PERTEMUAN 5-7 - ENCAPSULATION
    // ==========================================

    static class TiketWahana {

        private int pilihanWahana;
        private int jumlahTiket;

        // Constructor
        public TiketWahana() {
            pilihanWahana = 0;
            jumlahTiket = 0;
        }

        // Setter
        public void setPilihanWahana(int pilihanWahana) {
            this.pilihanWahana = pilihanWahana;
        }

        public void setJumlahTiket(int jumlahTiket) {
            if (jumlahTiket > 0) {
                this.jumlahTiket = jumlahTiket;
            }
        }

        // Getter
        public int getPilihanWahana() {
            return pilihanWahana;
        }

        public int getJumlahTiket() {
            return jumlahTiket;
        }
    }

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
    // PERTEMUAN 6-7 - DAFTAR WAHANA
    // ==========================================

    public static void daftarWahana() {
        System.out.println("\n====== DAFTAR WAHANA ======");
        System.out.println("1. Roller Coaster - Rp50.000");
        System.out.println("2. Bianglala      - Rp30.000");
        System.out.println("3. Rumah Hantu    - Rp25.000");
        System.out.println("4. Kora-Kora      - Rp35.000");
        System.out.println("===========================");
    }

    // ==========================================
    // PERTEMUAN 4 - FUNCTION RETURNING VALUE
    // ==========================================

    public static String namaWahana(int pilihan) {

        if (pilihan == 1) {
            return "Roller Coaster";
        } else if (pilihan == 2) {
            return "Bianglala";
        } else if (pilihan == 3) {
            return "Rumah Hantu";
        } else if (pilihan == 4) {
            return "Kora-Kora";
        } else {
            return "Wahana Tidak Dikenal";
        }
    }

    // ==========================================
    // PERTEMUAN 4 - FUNCTION DENGAN PARAMETER
    // PERTEMUAN 7 - CALL FRAME
    // ==========================================

    public static int hitungTotal(int harga, int jumlah) {

        // Simple variables dalam call frame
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
    // PERTEMUAN 6 - IMPLEMENTASI ENCAPSULATION
    // PERTEMUAN 7 - OBJECT CREATION
    // ==========================================

    public static void pesanTiket(Scanner input) {

        // Reference variable berada dalam call frame.
        // Objek TiketWahana dibuat di heap.
        TiketWahana pesanan = new TiketWahana();

        daftarWahana();

        System.out.print("Pilih wahana: ");
        int pilihan = input.nextInt();

        // Setter dan Getter
        pesanan.setPilihanWahana(pilihan);
        pilihan = pesanan.getPilihanWahana();

        // Simple variable
        int harga = 0;

        // PERTEMUAN 3 - CONTROL STATEMENT SWITCH
        switch (pilihan) {

            case 1:
                harga = 50000;
                break;

            case 2:
                harga = 30000;
                break;

            case 3:
                harga = 25000;
                break;

            case 4:
                harga = 35000;
                break;

            default:
                System.out.println("Pilihan wahana tidak tersedia!");
                return;
        }

        System.out.print("Jumlah tiket: ");
        int jumlah = input.nextInt();

        // Setter dan Getter
        pesanan.setJumlahTiket(jumlah);
        jumlah = pesanan.getJumlahTiket();

        // PERTEMUAN 3 - CONTROL STATEMENT IF ELSE
        if (jumlah > 0) {

            // PERTEMUAN 4 - FUNCTION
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

       Setiap method yang dipanggil akan memiliki
       call frame selama method tersebut berjalan.
    */

    /*
       B. CALL FRAMES - SIMPLE VARIABLES

       Contoh variabel sederhana:

       int pilihan;
       int harga;
       int jumlah;
       int total;

       Variabel lokal bertipe primitive merupakan
       bagian dari frame method yang menjalankannya.
    */

    /*
       C. CALL FRAMES - REFERENCE VARIABLES

       Contoh reference variables:

       Scanner input;
       TiketWahana pesanan;
       String nama;

       Variabel referensi menyimpan referensi objek.
       Objek dibuat menggunakan keyword new dan
       dialokasikan pada heap.
    */

    // ==========================================
    // PERTEMUAN 6-7 - MAIN METHOD
    // ==========================================

    public static void main(String[] args) {

        // PERTEMUAN 7 - REFERENCE VARIABLE
        // Objek Scanner dibuat menggunakan new.
        Scanner input = new Scanner(System.in);

        // PERTEMUAN 7 - SIMPLE VARIABLE
        int menu;

        // PERTEMUAN 6 - MENU UTAMA
        do {

            tampilkanMenu();

            System.out.print("Pilih menu: ");
            menu = input.nextInt();

            // PERTEMUAN 3 - CONTROL STATEMENT SWITCH
            switch (menu) {

                case 1:

                    // PERTEMUAN 7 - TYPICAL CALLING SEQUENCE
                    // main() memanggil pesanTiket()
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

        // Menutup Scanner
        input.close();
    }
}
