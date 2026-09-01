// Print multiplication table of a number
// Input: 3 → Output: 3 6 9 ... 30
public class s3 {

    static void table(int n) {
        int table;
        for (int i = 1; i <= 12; i++) {
            table = n * i;
            System.out.println(n + " * " + i + " = " + table);
        }

    }

    public static void main(String[] args) {
        table(3);
    }
}
