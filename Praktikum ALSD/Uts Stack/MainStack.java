public class MainStack {

    public static void main(String[] args) {
        Stack stack = new Stack(10);
        
        stack.push("ASD");
        stack.push("Basis Data");
        stack.push("RPL");
        stack.push("Aljabar");
        stack.push("Agama");
        System.out.println("---------------------------------");
        stack.print();
        System.out.println("---------------------------------");
        stack.pop();
        stack.pop();
        System.out.println("---------------------------------");
        stack.print();
        System.out.println("---------------------------------");
        stack.peek();
        System.out.println("---------------------------------");
        stack.clear();
        System.out.println("---------------------------------");
        stack.print();
    }
    
}