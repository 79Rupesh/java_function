public class d6 {
    void palidrom(String str) {
        String original = str;
        String reverse = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            reverse = reverse + str.charAt(i);
        }
        if (original.equals(reverse)) {
            System.out.println("Palindrome number");

        } else {
            System.out.println("not palindrome number");
        }

    }
    public static void main(String args[]){
        d6 Rupesh=new d6();
        Rupesh.palidrom("madam");
    }

}
