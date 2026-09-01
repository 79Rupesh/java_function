// Static method to find LCM of two numbers
// Input: 12, 15 → Output: 60

public class f9 {
    void LCM(int a, int b) {
        int max = 0;
        if (a > b) {
            max = a; // LCM=list common miltiple
                     // GCD=gresest common divission
        } else {
            max = b;
        }
        while (true) {
            if (max % a == 0 && max % b == 0) {
                System.out.println(max);
                break;

            }
            max++;
        }
    }
    public static void main(String[] args) {
        f9 Rupesh=new f9();
        Rupesh.LCM(12,15);
    }

}
