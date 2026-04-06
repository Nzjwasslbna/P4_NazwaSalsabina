import java.util.Scanner;
public class Latihan1{
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        float realisasi, kehadiran, tugas, uts, uas, total;
        float b_kehadiran, b_tugas, b_uts, b_uas;

        //S1 Statment Perintah
        System.out.print("Masukkan realisasi: ");
        realisasi = input.nextFloat();
        System.out.print("Masukkan kehadiran: ");
        kehadiran = input.nextFloat();
        System.out.print("Masukkan tugas: ");
        tugas = input.nextFloat();
        System.out.print("Masukkan uts: ");
        uts = input.nextFloat();
        System.out.print("Masukkan uas: ");
        uas = input.nextFloat();

        //P1 Proses 1
        b_kehadiran = (kehadiran/realisasi)*10;
        b_tugas = tugas*20/100;
        b_uts = uts*30/100;
        b_uas = uas*40/100;
        
        total = b_kehadiran + b_tugas + b_uts + b_uas;

        //S2 Statment Informasi
        System.out.println("\n=== Hasil ===");
        System.out.printf("Realisasi: %.0f\n", realisasi);
        System.out.printf("Kehadiran: %.0f\n", kehadiran);
        System.out.printf("Tugas: %.0f\n", tugas);
        System.out.printf("Uts: %.0f\n", uts);
        System.out.printf("Uas: %.0f\n", uas);
        System.out.printf("Total: %.2f\n", total);

        input.close();
    }
}
