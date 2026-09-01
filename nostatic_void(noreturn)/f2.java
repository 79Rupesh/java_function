// nostatic no void ki  two number ko sum kiye

public class f2 {
    void add(int a, int b) {
        int sum = 0;
        sum = a + b;
        System.out.println("sum : "+sum);
    }

    public static void main(String args[]) {
        f2 obj = new f2();
        obj.add(3, 4);

    }
}