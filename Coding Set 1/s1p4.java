import java.math.BigInteger;
import java.util.Scanner;
public class s1p4 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        try {
            BigInteger number = new BigInteger(in.next());
            boolean negative = number.signum() < 0;
            String digits = new StringBuilder(number.abs().toString()).reverse().toString();
            BigInteger reversed = new BigInteger(digits);
            System.out.println("Reversed number: " + (negative ? reversed.negate() : reversed));
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid integer.");
        }
    }
}