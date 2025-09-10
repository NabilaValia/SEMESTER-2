import java.util.Stack;

public class StackDemo {
    public static void main(String[] args) {
        Book book1 = new Book("1234", "Dasar Pemrograman");
        Book book2 = new Book("7145", "Hafalah Shalat Delisa");
        Book book3 = new Book("3562", "Muhammad Al-Fatih");

        Stack<Book> books = new Stack<>();
        books.push(book1);
        books.push(book2);
        books.push(book3);

        Book temp = books.peek();
        if (temp != null) {
            System.out.println("Hasil peek:");
            System.out.println(temp.toString());
        }

        Book temp2 = books.pop();
        if (temp2 != null) {
            System.out.println("\nHasil pop:");
            System.out.println(temp2.toString());
        }

        System.out.println("\nData stack setelah pop:");
        for (Book book : books) {
            System.out.println(book.toString());
        }

        System.out.println("\nIsi stack (debugging):");
        System.out.println(books);

        int posisi = books.search(book1);
        if (posisi != -1) {
            System.out.println("\nBook1 ditemukan di posisi ke-" + posisi + " dari atas stack");
        } else {
            System.out.println("\nBook1 tidak ditemukan di dalam stack");
        }
    }
}
