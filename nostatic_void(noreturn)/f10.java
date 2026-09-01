public class f10 {
    void GCD(int a,int b){
        int gcd=1;
        for(int i=1;i<=a && i<=b;i++){
            if(a%i==0 && b%i==0){
                gcd=i;
            }
        }
        System.out.println("GCD : "+gcd);
    }
    public static void main(String[] args) {
        f10 Rupesh=new f10();
        Rupesh.GCD(12,15);
    }
    
}
