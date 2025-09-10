import java.util.Scanner;  

public class PlatNomor {  
    public static void main(String[] args) {  
        char[] KODE = {'A', 'B', 'D', 'E', 'F', 'G', 'H', 'L', 'N', 'T'};  
        String[][] KOTA = {  
            {"BANTEN"},  
            {"JAKARTA"},  
            {"BANDUNG"},  
            {"CIREBON"},  
            {"BOGOR"},  
            {"PEKALONGAN"},  
            {"SEMARANG"},  
            {"SURABAYA"},  
            {"MALANG"},  
            {"TEGAL"}  
        };  
        System.out.println("Kode Plat dan Kota:");  
        for (int i = 0; i < KODE.length; i++) {  
            System.out.printf("%c  %s%n", KODE[i], KOTA[i][0]);  
        }  
        
        Scanner scanner = new Scanner(System.in);  
        System.out.print("Masukkan kode plat nomor (contoh: A, B, D, E, F, G, H, L, N, T): ");  
        char kodeInput = scanner.next().charAt(0);  
        String kota = findCity(KODE, KOTA, kodeInput);  

        if (kota != null) {  
            System.out.println("Kota untuk kode plat " + kodeInput + " adalah: " + kota);  
        } else {  
            System.out.println("Kode plat tidak ditemukan.");  
        }  
    }  
    private static String findCity(char[] kode, String[][] kota, char kodeInput) {  
        for (int i = 0; i < kode.length; i++) {  
            if (kode[i] == kodeInput) {  
                return kota[i][0]; 
            }  
        }  
        return null; 
    }  
}