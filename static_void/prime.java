//  Print prime numbers between 1 and N
// Input: 10 → Output: 2 3 5 7

public class prime {
    static void Prime(int num) {
        int i;
        int count = 0;
        for (i = 1; i <= num; i++) {
            if (num % i == 0) {
                count++;
            }
        }
        if (count == 2) {
            System.out.println("prime number");
        } else {
            System.out.println("not prime number");
        }

    }

    public static void main(String[] args) {
        Prime(13);
    }
}
