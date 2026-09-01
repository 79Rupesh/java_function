public class d3 {
    int num(int a, int b) {
        if (a > b) {
            return a;
        } else {
            return b;
        }

    }

    public static void main(String[] args) {
        d3 Rupesh = new d3();
        int result = Rupesh.num(3, 5);
        System.out.println("Maximum number : " + result);
    }

}
