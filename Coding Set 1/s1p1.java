import java.util.Scanner;
public class s1p1 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter N: ");
        if (!in.hasNextInt()) { System.out.println("Please enter a valid integer."); return; }
        int n = in.nextInt();
        if (n < 0) { System.out.println("N must be non-negative."); return; }
        System.out.print("Numbers: ");
        for (int i = 1; i <= n; i++) {
            if (i > 1) System.out.print(" ");
            System.out.print(i);
        }
        System.out.println();
    }
}