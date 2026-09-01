public class d8 {
    int isprime(int num) {
        int count = 0;
        for (int i = 1; i <= num; i++) {
            if (num % i == 0) {
                count++;
            }
        }
        if (count == 2) {
            System.out.println("prime number");
        } else {
            System.out.println("not prime number");
        }
        return count;
    }

    public static void main(String[] args) {
        d8 Rupesh = new d8();
        Rupesh.isprime(13);

    }

}
