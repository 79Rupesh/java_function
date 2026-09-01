//  Print factorial of a number
// Input: 4 → Output: 24

public class s7 {
    static void factorial(int n){
        int fact=1;
        for(int i=1;i<=n;i++){
            fact=fact*i;

        }
        System.out.println(fact);
    }
    public static void main(String[] args) {
        factorial(5);
    }
    
}
