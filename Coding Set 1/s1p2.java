import java.util.Scanner;
public class s1p2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter N: ");
        if (!in.hasNextInt()) { System.out.println("Please enter a valid integer."); return; }
        int n = in.nextInt();
        if (n < 0) { System.out.println("N must be non-negative."); return; }
        System.out.print("Even numbers: ");
        boolean first = true;
        for (int i = 2; i <= n;) {
            if (!first) System.out.print(" ");
            System.out.print(i);
            first = false;
            if (n - i < 2) break;
            i += 2;
        }
        System.out.println();
    }
}