// Static method to calculate factorial
// Input: 5 → Output: 120
public class f5 {
    void factorial(int n){
        int fact=1;
        for(int i=1;i<=n;i++){
            fact=fact*i;
        }
        System.out.println(fact);
    }
    public static void main(String[] args) {
        f5 Rupesh=new f5();
        Rupesh.factorial(5);
    }
    
}
