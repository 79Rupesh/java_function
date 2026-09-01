// Method to check Armstrong number
//  Input: 153 → Output: true
public class g8 {
    boolean Armstrong(int n) {
        int temp = n;
        int b = 0;
        int sum = 0;
        while (0 < temp) {
            b = temp % 10;
            sum = sum + (b * b * b);
            temp = temp / 10;
        }
        if (n == sum) {
            return true;
        } else {
            return false;
        }

    }

    public static void main(String[] args) {
        g8 obj = new g8();
        boolean result = obj.Armstrong(153);
        System.out.println("Armstrong number hai : " + result);
    }

}
