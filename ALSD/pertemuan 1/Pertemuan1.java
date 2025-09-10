public class Pertemuan1 {  
    public static void main(String[] args) {  
        for (int i = 1; i <= 15; i++) {  
            if (i == 6 || i == 10) {  
                continue; 
            }  
            if (i % 2 == 1) {  
                System.out.print("* ");  
            } else {  
                System.out.print(i + " "); 
            }  
        }  
    }  
}