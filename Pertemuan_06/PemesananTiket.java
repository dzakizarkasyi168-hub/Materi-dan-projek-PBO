package Pertemuan_06;

import java.util.Scanner;

public class PemesananTiket {

    // Pertemuan 5-6 - Implementasi Encapsulation
    static class TiketWahana {

        // Pertemuan 5 - Private Attribute
        private int pilihanWahana;
        private int jumlahTiket;

        // Pertemuan 5 - Constructor
        public TiketWahana() {
            pilihanWahana = 0;
            jumlahTiket = 0;
        }

        // Pertemuan 5 - Setter
        public void setPilihanWahana(int pilihanWahana) {
            this.pilihanWahana = pilihanWahana;
        }

        public void setJumlahTiket(int jumlahTiket) {
            if (jumlahTiket > 0) {
                this.jumlahTiket = jumlahTiket;
            }
        }

        // Pertemuan 5 - Getter
        public int getPilihanWahana() {
            return pilihanWahana;
        }

        public int getJumlahTiket() {
            return jumlahTiket;
        }
    }

    // Pertemuan 4 - Function Void
    public static void tampilkanMenu() {
        System.out.println("\n================================");
        System.out.println("       WAHANA THEME PARK");
        System.out.println("================================");
        System.out.println("1. Pesan Tiket");
        System.out.println("2. Lihat Daftar Wahana");
        System.out.println("3. Keluar");
        System.out.println("================================");
    }

    // Pertemuan 6 - Informasi Wahana
    public static void daftarWahana() {
        System.out.println("\n====== DAFTAR WAHANA ======");
        System.out.println("1. Roller Coaster - Rp50.000");
        System.out.println("2. Bianglala      - Rp30.000");
        System.out.println("3. Rumah Hantu    - Rp25.000");
        System.out.println("===========================");
    }

    // Pertemuan 4 - Function Returning Value
    public static String namaWahana(int pilihan) {
        if (pilihan == 1) {
            return "Roller Coaster";
        } else if (pilihan == 2) {
            return "Bianglala";
        } else {
            return "Rumah Hantu";
        }
    }

    // Pertemuan 4 - Function dengan Parameter
    public static int hitungTotal(int harga, int jumlah) {
        return harga * jumlah;
    }

    // Pertemuan 4 - Function Void dengan Parameter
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

    // Pertemuan 6 - Implementasi Encapsulation dalam Case Study
    public static void pesanTiket(Scanner input) {

        TiketWahana pesanan = new TiketWahana();

        daftarWahana();

        System.out.print("Pilih wahana: ");
        int pilihan = input.nextInt();

        // Pertemuan 5 - Setter
        pesanan.setPilihanWahana(pilihan);

        // Pertemuan 5 - Getter
        pilihan = pesanan.getPilihanWahana();

        int harga = 0;

        // Pertemuan 3 - Control Statement: Switch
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

            default:
                System.out.println("Pilihan wahana tidak tersedia!");
                return;
        }

        System.out.print("Jumlah tiket: ");
        int jumlah = input.nextInt();

        // Pertemuan 5 - Setter dan Getter
        pesanan.setJumlahTiket(jumlah);
        jumlah = pesanan.getJumlahTiket();

        // Pertemuan 3 - Control Statement: If Else
        if (jumlah > 0) {

            // Pertemuan 4 - Function
            String nama = namaWahana(pilihan);

            int total = hitungTotal(harga, jumlah);

            tampilkanDetail(nama, harga, jumlah, total);

        } else {
            System.out.println("Jumlah tiket harus lebih dari 0!");
        }
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int menu;

        // Pertemuan 6 - Menu Utama
        do {
            tampilkanMenu();

            System.out.print("Pilih menu: ");
            menu = input.nextInt();

            // Pertemuan 3 - Control Statement: Switch
            switch (menu) {

                case 1:
                    pesanTiket(input);
                    break;

                case 2:
                    daftarWahana();
                    break;

                case 3:
                    System.out.println("Terima kasih telah berkunjung!");
                    break;

                default:
                    System.out.println("Menu tidak tersedia!");
            }

        } while (menu != 3);

        input.close();
    }
}
