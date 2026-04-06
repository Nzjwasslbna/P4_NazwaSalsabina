import java.util.Scanner;
public class Latihan3 {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);   
        
        double makan = 35000;
        double transport = 20000;
        double belanja = 45000;
        double total, diskon, bayar;

        total = makan + transport + belanja;
        diskon = total * 0.10;
        bayar = total - diskon;

        System.out.println("\n HASIL");
        System.out.println("Total sebelum diskon: " + total);
        System.out.println("Diskon (10%): " + diskon);
        System.out.println("Total setelah diskon: " + bayar);

        input.close();
    }
}
