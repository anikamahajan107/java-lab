import java.math.BigInteger;
import java.util.Scanner;
public class s1p10 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter two integers: ");
        try {
            BigInteger a = new BigInteger(in.next()).abs();
            BigInteger b = new BigInteger(in.next()).abs();
            while (b.signum() != 0) {
                BigInteger remainder = a.remainder(b);
                a = b;
                b = remainder;
            }
            System.out.println("GCD: " + a);
        } catch (NumberFormatException e) {
            System.out.println("Please enter two valid integers.");
        } catch (java.util.NoSuchElementException e) {
            System.out.println("Please enter two integers.");
        }
    }
}