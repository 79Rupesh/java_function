public class g10 {
    boolean leapyear(int year) {
        if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
            return true;
        } else {
            return false;
        }

    }

    public static void main(String[] args) {
        g10 obj = new g10();
        boolean result = obj.leapyear(2028);
        System.out.println("leap year hai : " + result);
    }

}
