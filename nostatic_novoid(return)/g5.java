//  Method to find length of a string
// Input: "hello" → Output: 5
public class g5 {
    int string(String str) {
        int count = 0;
        for (int i = 0; i < str.length(); i++) {
            count++;
        }
        return count;
    }

    public static void main(String[] args) {
        g5 Rupesh = new g5();
        int result = Rupesh.string("hello");
        System.out.println(result);
    }

}
