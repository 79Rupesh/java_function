// Static method to reverse a number
 // Input: 123 → Output: 321
public class f11 {
    void reverce(int a) {
        int rev = 0;
        int n=0;
        while (0 < a) {
            
            n = a % 10;

            rev = rev * 10 + n;
            a=a/10;

        }
        System.out.println(rev);
    }

    public static void main(String[] args) {
        f11 Rupesh = new f11();
        Rupesh.reverce(123);
    }

}
