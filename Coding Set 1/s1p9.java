import java.util.Scanner;
public class s1p9 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter the number of rows: ");
        if (!in.hasNextInt()) { System.out.println("Please enter a valid integer."); return; }
        int rows = in.nextInt();
        if (rows < 0) { System.out.println("The number of rows must be non-negative."); return; }
        for (int row = 1; row <= rows; row++) {
            for (int col = 1; col <= row; col++) System.out.print("*");
            System.out.println();
        }
    }
}