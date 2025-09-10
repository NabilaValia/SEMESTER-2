public class ModifMainStack {
    public static void main(String[] args) {
        Stack stack = new Stack(10);

        System.out.println("==== Menambahkan Data ke Stack ====");
        stack.push("ASD");
        stack.push("Basis Data");
        stack.push("RPL");
        stack.push("Aljabar");
        stack.push("Agama");

        System.out.println("\n---------------------------------");
        stack.print();

        System.out.println("\n---------------------------------");
        System.out.println("==== Melakukan Pop ====");
        stack.pop();
        stack.pop();

        System.out.println("\n---------------------------------");
        stack.print();

        System.out.println("\n---------------------------------");
        stack.peek();

        System.out.println("\n---------------------------------");
        stack.clear();

        System.out.println("\n---------------------------------");
        stack.print();
    }
}
