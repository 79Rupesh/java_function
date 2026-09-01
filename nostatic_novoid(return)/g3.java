//  Method to check if number is odd
// Input: 7 → Output: true
public class g3 {
    boolean num(int a) {

        if (a % 2 == 0) {
            return true;
        } else {
            return false;

        }

    }
    public static void main(String[] args) {
        g3 obj=new g3();
        boolean result=obj.num(98);
        System.out.println("Even hai : " + result);
    }

}
