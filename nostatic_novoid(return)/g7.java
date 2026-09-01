// Method to find sum of digits of a number
 // Input: 123 → Output: 6
public class g7 {
    int sumofdigit(int a) {
        int sum = 0;
        int b = 0;
        while (0 < a) {
            b = a % 10;
            sum = sum + b;
            a = a / 10;
        }
        return sum;
    }

    public static void main(String[] args) {
        g7 obj = new g7();
        int result = obj.sumofdigit(12345);
        System.out.println("sum of digit : " + result);
    }

}
