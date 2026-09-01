// Static method to check prime number
// Input: 11 → Output: true

public class f12 {
    void isprime(int n) {
        int i = 1;
        int count = 0;
        while (i <= n) {
            if (n % i == 0) {
                count++;
            }
            i++;

            if (count == 2) {
                System.out.println("is prime");
                break;
            } else {
                System.out.println("not prime");
                break;
            }

        }
    }
    public static void main(String[] args) {
        f12 Rupesh=new f12();
        Rupesh.isprime(13);
    }
}







/*
 * public static void main(String[] args) {
 * int num = 20;
 * int i = 1;
 * int count = 0;
 * while (i <= num) {
 * if (num % i == 0) {
 * count++;
 * 
 * }
 * i++;
 * }
 * if (count == 2) {
 * System.out.println("is prime");
 * } else {
 * System.out.println("not prime");
 * }
 * }
 * 
 * }
 */