//  Method to count vowels in a string
// Input: "apple" → Output: 2
public class g6 {
    int countvowel(String str) {
        int count = 0;
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (ch == 'a' || ch == 'i' || ch == 'o' || ch == 'u' || ch == 'e' || ch == 'A' || ch == 'E' || ch == 'O'
                    || ch == 'U') {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        g6 Rupesh = new g6();
        int result = Rupesh.countvowel("sjheegkdhe");
        System.out.println("count vowel : " + result);
    }
}