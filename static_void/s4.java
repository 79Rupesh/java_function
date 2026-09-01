// Print even numbers between 1 and N
// Input: 10 → Output: 2 4 6 8 10

public class s4 {
    static void number(int num) {
        System.out.println("Even number : ");
        for (int i = 1; i <= num; i++) {
            if (i % 2 == 0) {
                System.out.println(i);
            }
        }

    }

    public static void main(String[] args) {
        number(10);
    }

}
