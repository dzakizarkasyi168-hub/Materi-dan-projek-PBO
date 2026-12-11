
package Pertemuan_05;

import java.util.Scanner;

public class PemesananTiket {

    // Pertemuan 5 - Encapsulation
    // Class TiketWahana digabung dalam satu file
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
            this.jumlahTiket = jumlahTiket;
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
        System.out.println("================================");
        System.out.println("      PEMESANAN TIKET WAHANA");
        System.out.println("================================");
        System.out.println("1. Roller Coaster - Rp50.000");
        System.out.println("2. Bianglala      - Rp30.000");
        System.out.println("3. Rumah Hantu    - Rp25.000");
        System.out.println("================================");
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

        System.out.println("\n================================");
        System.out.println("        DETAIL PEMESANAN");
        System.out.println("================================");
        System.out.println("Wahana: " + nama);
        System.out.println("Harga Tiket: Rp" + harga);
        System.out.println("Jumlah Tiket: " + jumlah);
        System.out.println("--------------------------------");
        System.out.println("Total Pembayaran: Rp" + total);
        System.out.println("================================");
        System.out.println("Terima kasih telah memesan!");
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int pilihan, jumlah, harga = 0, total;

        // Pertemuan 4 - Memanggil Function
        tampilkanMenu();

        System.out.print("Pilih wahana: ");
        pilihan = input.nextInt();

        System.out.print("Jumlah tiket: ");
        jumlah = input.nextInt();

        // Pertemuan 5 - Membuat Object
        TiketWahana pesanan = new TiketWahana();

        // Pertemuan 5 - Menggunakan Setter
        pesanan.setPilihanWahana(pilihan);
        pesanan.setJumlahTiket(jumlah);

        // Pertemuan 5 - Menggunakan Getter
        pilihan = pesanan.getPilihanWahana();
        jumlah = pesanan.getJumlahTiket();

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
                input.close();
                return;
        }

        // Pertemuan 3 - Control Statement: If Else
        if (jumlah > 0) {

            // Pertemuan 4 - Memanggil Function
            String nama = namaWahana(pilihan);

            total = hitungTotal(harga, jumlah);

            tampilkanDetail(nama, harga, jumlah, total);

        } else {
            System.out.println("Jumlah tiket harus lebih dari 0!");
        }

        input.close();
    }
}
