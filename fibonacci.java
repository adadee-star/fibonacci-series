import java.util.Scanner;

/**
 * Simple program to display Fibonacci series till N (first N terms).
 * Assumption: "till N" means print the first N Fibonacci numbers.
 *
 * Usage (PowerShell):
 * 1) Compile:
 * javac "c:\\Users\\adamo\\OneDrive\\Desktop\\java course\\fibonacci
 * series\\fibonacci.java"
 * 2) Run and enter N when prompted:
 * java -cp "c:\\Users\\adamo\\OneDrive\\Desktop\\java course\\fibonacci series"
 * fibonacci
 */
public class fibonacci {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N (number of terms): ");
        if (!sc.hasNextLong()) {
            System.out.println("Invalid input. Please enter a non-negative integer.");
            sc.close();
            return;
        }

        long N = sc.nextLong();
        sc.close();

        if (N <= 0) {
            System.out.println("No terms to display for N <= 0");
            return;
        }

        long a = 0L, b = 1L;
        // Print the first N Fibonacci numbers
        for (long i = 1; i <= N; i++) {
            System.out.print(a);
            if (i < N)
                System.out.print(" ");
            long next = a + b;
            a = b;
            b = next;
        }
        System.out.println();
    }
}
