

public class appointmentAvailability {
    public static int age = 20;
    public static boolean insured = true;
    public static int available = 2;

    public static void main (String[] args) {
        if (age >= 18 && insured && available > 0){
            available -= 1;
            System.out.println("is available, how many open left = " + available);
        }else {
            System.out.println("not available");
        }
    }
}
