// Print Fibonacci series up to N terms
// Input: 5 → Output: 0 1 1 2 3

public class s6 {
    static void Fibonacci(int n) {
        int a = 0;
        int b = 1;
        int c;
        for (int i = 0; i < n; i++) {
            System.out.print(a + " ");
            c = a + b;
            a = b;
            b = c;
        }

    }

    public static void main(String[] args) {
        Fibonacci(5);
    }

}
