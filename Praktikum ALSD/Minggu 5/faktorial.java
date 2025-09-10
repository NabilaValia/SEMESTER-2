 
import java.util.Scanner;

class Faktorial {  
    public int faktorialBF(int n) {  
        int faktorial = 1;  
        for (int i = 1; i <= n; i++) {  
            faktorial *= i;  
        }  
        return faktorial;  
    }  
    public int faktorialDC(int n) {  
        if (n == 1) {  
            return 1;  
        } else {  
            return n * faktorialDC(n - 1);  
        }  
    }  
}  
class MainFaktorial {  
    public static void main(String[] args) {  
        Scanner input = new Scanner(System.in);  
        
        System.out.print("Masukkan nilai: ");  
        int n = input.nextInt();  
        
        Faktorial fk = new Faktorial();  
        System.out.println("Nilai faktorial " + n + " menggunakan BF: " + fk.faktorialBF(n));  
        System.out.println("Nilai faktorial " + n + " menggunakan DC: " + fk.faktorialDC(n));  
    }  
}  