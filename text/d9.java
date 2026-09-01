public class d9 {
    int LCM(int a,int b){
        int max=0;
        if(a>b) {
            max=a;
            
        }else{
            max=b;
        }
        for(int i=max; ;i++){
            if(i%a==0 && i%b==0){
                return i;
            }
        }
        
    }
    public static void main(String[] args) {
        d9 Rupesh=new d9();
        int result=Rupesh.LCM(12,15);
        System.out.println(result);
    }
    
}
