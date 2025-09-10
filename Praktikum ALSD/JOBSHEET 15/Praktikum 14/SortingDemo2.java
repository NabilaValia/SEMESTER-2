import java.util.ArrayList;
import java.util.Collections;

public class SortingDemo2 {
    public static void main(String[] args) {
        ArrayList<Customer> customers = new ArrayList<>();
        customers.add(new Customer("Zainab"));
        customers.add(new Customer("Andi"));
        customers.add(new Customer("Rara"));

    
        customers.sort((c1, c2) -> c1.name.compareTo(c2.name));
        
        System.out.println(customers);
    }
}
