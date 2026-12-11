import java.util.Scanner;
public class s1p6 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        if (!in.hasNextLong()) { System.out.println("Please enter a valid integer."); return; }
        long n = in.nextLong();
        boolean prime = n >= 2;
        for (long d = 2; prime && d <= n / d; d++) {
            if (n % d == 0) prime = false;
        }
        System.out.println(prime ? "Prime Number" : "Not a Prime Number");
    }
}