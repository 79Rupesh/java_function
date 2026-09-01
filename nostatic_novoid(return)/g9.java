// Method to find LCM of two numbers
// Input: 4, 5 → Output: 20
public class g9 {
    int LCM(int a, int b) {
        int max = 0;
        if (a > b) {
            max = a;
        } else {
            max = b;
        }
        for (int i = max;; i++) {
            if (i % a == 0 && i % b == 0) {
                return max;
            }
            max++;

        }
    }

    public static void main(String[] args) {
        g9 obj = new g9();
        int result = obj.LCM(12, 15);
        System.out.println("LCM of number : " + result);
    }

}
