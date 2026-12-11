import java.math.BigInteger;
import java.util.Scanner;
public class s1p7 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        try {
            String digits = new BigInteger(in.next()).abs().toString();
            int sum = 0;
            for (char digit : digits.toCharArray()) sum += digit - '0';
            System.out.println("Sum of digits: " + sum);
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid integer.");
        }
    }
}