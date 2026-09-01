// Method to find minimum of two numbers
// Input: 8, 5 → Output: 5
public class g2 {
    int min(int a, int b) {
        if (a > b) {
            return b;
        } else {
            return a;
        }
    }
    public static void main(String[] args) {
        g2 Rupesh = new g2();
        int result = Rupesh.min(2, 4);
        System.out.println(result);
    }

}
