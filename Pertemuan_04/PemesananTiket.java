
package Pertemuan_04;

import java.util.Scanner;

public class PemesananTiket {

    // Pertemuan 4 - Function Void
    public static void tampilkanMenu() {
        System.out.println("=== PEMESANAN TIKET WAHANA ===");
        System.out.println("1. Roller Coaster");
        System.out.println("2. Bianglala");
        System.out.println("3. Rumah Hantu");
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

        System.out.println("\n=== DETAIL PEMESANAN ===");
        System.out.println("Wahana: " + nama);
        System.out.println("Harga Tiket: Rp" + harga);
        System.out.println("Jumlah Tiket: " + jumlah);
        System.out.println("Total Pembayaran: Rp" + total);
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int pilihan, jumlah, harga = 0, total;

        // Pertemuan 4 - Pemanggilan Function
        tampilkanMenu();

        System.out.print("Pilih wahana: ");
        pilihan = input.nextInt();

        System.out.print("Jumlah tiket: ");
        jumlah = input.nextInt();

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

            // Pertemuan 4 - Pemanggilan Function Returning Value
            String nama = namaWahana(pilihan);

            // Pertemuan 4 - Pemanggilan Function dengan Parameter
            total = hitungTotal(harga, jumlah);

            // Pertemuan 4 - Pemanggilan Function Void
            tampilkanDetail(nama, harga, jumlah, total);

        } else {
            System.out.println("Jumlah tiket harus lebih dari 0!");
        }

        input.close();
    }
}
