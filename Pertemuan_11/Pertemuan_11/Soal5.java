import java.util.InputMismatchException;
import java.util.Scanner;

public class Soal5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan bilangan a: ");
                int a = sc.nextInt();

                System.out.print("Masukkan bilangan b: ");
                int b = sc.nextInt();

                int hasil = a / b;
                System.out.println("Hasil pembagian: " + hasil);
                break; // Keluar dari loop jika pembagian berhasil.

            } catch (InputMismatchException | ArithmeticException e) {
                if (e instanceof InputMismatchException) {
                    System.out.println("Input harus berupa bilangan bulat!");
                    sc.next(); // Buang token yang bukan angka.
                } else {
                    System.out.println("Tidak dapat membagi dengan nol!");
                }
            } finally {
                System.out.println("--- Proses pengecekan selesai ---");
            }
        }

        sc.close();
    }
}
