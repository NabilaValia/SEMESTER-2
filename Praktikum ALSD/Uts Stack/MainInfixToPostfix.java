import java.util.Scanner;

public class MainInfixToPostfix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        InfixToPostfix convert = new InfixToPostfix();

        System.out.println("=============================");
        System.out.println(" Konversi Infix ke Postfix");
        System.out.println("=============================\n");

        System.out.print("Masukkan ekspresi infix: ");
        String ekspresi = sc.nextLine();
        System.out.println("-----------------------------");


        String hasil = convert.konversiInfixToPostfix(ekspresi);

        System.out.println("Ekspresi Infix   : " + ekspresi);
        System.out.println("Ekspresi Postfix : " + hasil);

        System.out.println("=============================");

        sc.close();
    }
}
