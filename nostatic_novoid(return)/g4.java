public class g4 {

    int table(int n) {
        int i = 1;
        int result = 0;
        for (i = 1; i <= 10; i++) {
            System.out.println(n + " * " + i + " = " + n * i);
        }
        return result;

    }

    public static void main(String[] args) {
        g4 Rupesh = new g4();
        Rupesh.table(7);

    }
}
