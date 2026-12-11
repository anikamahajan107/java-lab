import java.math.BigInteger;
import java.util.Scanner;
public class s1p8 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter the number of terms: ");
        if (!in.hasNextInt()) { System.out.println("Please enter a valid integer."); return; }
        int n = in.nextInt();
        if (n < 0) { System.out.println("The number of terms must be non-negative."); return; }
        BigInteger a = BigInteger.ZERO, b = BigInteger.ONE;
        System.out.print("Fibonacci series: ");
        for (int i = 0; i < n; i++) {
            if (i > 0) System.out.print(" ");
            System.out.print(a);
            BigInteger next = a.add(b);
            a = b;
            b = next;
        }
        System.out.println();
    }
}