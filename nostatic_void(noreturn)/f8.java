//  Static method to calculate power (a^b)
// Input: 2, 3 → Output: 8
public class f8 {
    void power(int a,int b){
        int power=1;
        for(int i=1;i<=b;i++){
            power=power*a;

        }System.out.println(power);

    }
    public static void main(String[] args) {
        f8 Rupesh = new f8();
        Rupesh.power(2,3);
    }
    
}
