import java.math.BigInteger;
import java.util.Scanner;
public class s1p3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter N: ");
        if (!in.hasNextInt()) { System.out.println("Please enter a valid integer."); return; }
        int n = in.nextInt();
        if (n < 0) { System.out.println("N must be non-negative."); return; }
        BigInteger value = BigInteger.valueOf(n);
        BigInteger sum = value.multiply(value.add(BigInteger.ONE)).divide(BigInteger.TWO);
        System.out.println("Sum: " + sum);
    }
}