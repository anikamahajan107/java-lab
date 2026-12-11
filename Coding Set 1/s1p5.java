import java.math.BigInteger;
import java.util.Scanner;
public class s1p5 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter a non-negative integer: ");
        if (!in.hasNextInt()) { System.out.println("Please enter a valid integer."); return; }
        int n = in.nextInt();
        if (n < 0) { System.out.println("Factorial is not defined for negative integers."); return; }
        BigInteger result = BigInteger.ONE;
        for (int i = 2; i <= n; i++) result = result.multiply(BigInteger.valueOf(i));
        System.out.println(n + "! = " + result);
    }
}