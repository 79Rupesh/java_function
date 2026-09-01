//  Print reverse of a number
// Input: 123 → Output: 321
public class s5 {
    static void revrse(int num) {

        while (0 < num) {

            num = num / 10;
        }
        System.out.println(num);

    }

    public static void main(String[] args) {
        revrse(123);
    }
}
