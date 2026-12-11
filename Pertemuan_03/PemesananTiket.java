package Pertemuan_03;

import java.util.Scanner;

public class PemesananTiket {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int pilihan, jumlah, harga = 0, total;

        System.out.println("=== PEMESANAN TIKET WAHANA ===");
        System.out.println("1. Roller Coaster");
        System.out.println("2. Bianglala");
        System.out.println("3. Rumah Hantu");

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
            total = harga * jumlah;

            System.out.println("\n=== DETAIL PEMESANAN ===");

            if (pilihan == 1) {
                System.out.println("Wahana: Roller Coaster");
            } else if (pilihan == 2) {
                System.out.println("Wahana: Bianglala");
            } else {
                System.out.println("Wahana: Rumah Hantu");
            }

            System.out.println("Harga Tiket: Rp" + harga);
            System.out.println("Jumlah Tiket: " + jumlah);
            System.out.println("Total Pembayaran: Rp" + total);

        } else {
            System.out.println("Jumlah tiket harus lebih dari 0!");
        }

        input.close();
    }
}