public class d4 {
    int factorial(int n) {
        int fact = 1;
        for (int i = 1; i <= n; i++) {
            fact = fact * i;
        }
        return fact;
    }

    public static void main(String[] args) {
        d4 Rupesh = new d4();
        int result = Rupesh.factorial(5);
        System.out.println("Factorial : " + result);
    }
}
