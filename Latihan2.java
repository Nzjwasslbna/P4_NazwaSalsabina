import java.util.Scanner;
public class Latihan2 {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        double makan, transport, belanja, total;
        double b_makan, b_transport, b_belanja;
        
        System.out.print("Masukkan biaya makan: "); 
        makan = input.nextDouble();
        System.out.print("Masukkan biaya transport: ");
        transport = input.nextDouble();
        System.out.print("Masukkan biaya belanja: ");
        belanja = input.nextDouble();

        total = makan + transport + belanja;
        b_makan = (makan/total)*100;
        b_transport = (transport/total)*100;
        b_belanja = (belanja/total)*100;
        
        System.out.println("\n Presentase ");
        System.out.printf("Biaya Makan: %.2f%%\n", b_makan);
        System.out.printf("Biaya Transport: %.2f%%\n", b_transport);
        System.out.printf("Biaya Belanja: %.2f%%\n", b_belanja);

        input.close();
    }
}
