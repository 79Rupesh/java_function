// nostatic and return type functin
// Create an object method to add two numbers
// Input: 3, 4 → Output: 7

public class g1 {
    int add(int a, int b) {
        int sum = a + b;

        return sum;
    }

    public static void main(String[] args) {
        g1 Rupesh = new g1();
        int sum = Rupesh.add(2, 7);
        System.out.println(sum);
    }

}
