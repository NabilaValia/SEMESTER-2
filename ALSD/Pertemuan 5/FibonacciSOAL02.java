import java.util.HashMap;
import java.util.Map;

public class FibonacciSOAL02 {
 
    public static int fibonacciBruteForce(int n) {
        if (n <= 1) {
            return n;
        }
        return fibonacciBruteForce(n - 1) + fibonacciBruteForce(n - 2);
    }

private static Map<Integer, Integer> memo = new HashMap<>();

public static int fibonacciDivideConquer(int n) {
        if (n <= 1) {
            return n;
        }
        if (!memo.containsKey(n)) {
            memo.put(n, fibonacciDivideConquer(n - 1) + fibonacciDivideConquer(n - 2));
        }
        return memo.get(n);
    }

    public static void main(String[] args) {
        int n = 15;

        System.out.println("Brute Force Fibonacci(" + n + "): " + fibonacciBruteForce(n));
        System.out.println("Divide & Conquer Fibonacci(" + n + "): " + fibonacciDivideConquer(n));
    }
}
