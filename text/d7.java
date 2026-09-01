public class d7 {
    int num(int n) {
        int count = 0;

        while (0 < n) {
            count++;
            n = n / 10;
        }
        return count;
    }

    public static void main(String[] args) {
        d7 Rupesh = new d7();
        int result = Rupesh.num(121);
        System.out.println("count digit number : " + result);
    }
}
