// no static no return ki help se n number ki table print karo
public class f1 {
    void table(int n) {
        for (int i = 1; i <= 10; i++) {
            System.out.println(n + " * " + i + " = " + (n * i));
        }
    }

    public static void main(String[] args) {
        f1 obj = new f1();
        obj.table(7);
    }
}