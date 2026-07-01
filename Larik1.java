import java.util.Scanner;
import java.util.InputMismatchException;

public class Larik1 {
    public static void main(String args[]) {
        Scanner masuk = new Scanner(System.in);
        float nilai[] = new float[5];
        
        System.out.println("masukkan 5 buah data nilai");
        
        int i = 0;
        while (i < 5) {
            try {
                System.out.print("Data ke" + (i + 1) + ": ");
                nilai[i] = masuk.nextFloat();
                i++; // Hanya lanjut ke data berikutnya jika inputnya BENAR (angka)
            } catch (InputMismatchException e) {
                System.out.println("⚠️ ERROR: Kamu memasukkan huruf! Tolong masukkan ANGKA saja.");
                masuk.next(); // Membersihkan inputan salah yang tersangkut di scanner
            }
        }
        
        System.out.println("\ndata nilai yang dimasukkan");
        for (int j = 0; j < 5; j++) {
            System.out.println(nilai[j]);
        }
        
        masuk.close();
    }
}