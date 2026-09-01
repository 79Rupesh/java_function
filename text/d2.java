public class d2 {
    boolean num(int a){
        if(a%2==0){
            return true;

        }else{
            return false;
        }
    }
    public static void main(String[] args) {
        d2 Rupesh=new d2();
        boolean result=Rupesh.num(3);
        System.out.println("Even number hai : "+result);

    }
}
