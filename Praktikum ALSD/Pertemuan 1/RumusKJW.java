import java.util.Scanner;  

public class RumusKJW {  
    public static void main(String[] args) {  
        Scanner scanner = new Scanner(System.in);  
        int pilihan;  
        do {  
            System.out.println("\nMenu:");  
            System.out.println("1. Hitung Kecepatan");  
            System.out.println("2. Hitung Jarak");  
            System.out.println("3. Hitung Waktu");  
            System.out.println("0. Keluar");  
            System.out.print("Pilih nomor menu: ");  
            pilihan = scanner.nextInt();  
            
            switch (pilihan) {  
                case 1:  
                    hitungKecepatan(scanner);  
                    break;  
                case 2:  
                    hitungJarak(scanner);  
                    break;  
                case 3:  
                    hitungWaktu(scanner);  
                    break;  
                case 0:  
                    System.out.println("Terima kasih!");  
                    break;  
                default:  
                    System.out.println("Pilihan tidak valid.");  
            }  
        } while (pilihan != 0);  
    }  
    private static void hitungKecepatan(Scanner scanner) {  
        System.out.print("Masukkan jarak (s): ");  
        double jarak = scanner.nextDouble();  
        System.out.print("Masukkan waktu (t): ");  
        double waktu = scanner.nextDouble();  
        System.out.println("Kecepatan (v) adalah: " + (jarak / waktu) + " m/s");  
    }  
    private static void hitungJarak(Scanner scanner) {  
        System.out.print("Masukkan kecepatan (v): ");  
        double kecepatan = scanner.nextDouble();  
        System.out.print("Masukkan waktu (t): ");  
        double waktu = scanner.nextDouble();  
        System.out.println("Jarak (s) adalah: " + (kecepatan * waktu) + " m");  
    }  
    private static void hitungWaktu(Scanner scanner) {  
        System.out.print("Masukkan jarak (s): ");  
        double jarak = scanner.nextDouble();  
        System.out.print("Masukkan kecepatan (v): ");  
        double kecepatan = scanner.nextDouble();  
        System.out.println("Waktu (t) adalah: " + (jarak / kecepatan) + " s");  
    }  
}