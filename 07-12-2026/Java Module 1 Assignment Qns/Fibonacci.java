import java.util.Scanner;

public class Fibonacci {

    static void iteration(int n) {
        int a = 0, b = 1;

        for (int i = 0; i < n; i++) {
            System.out.print(a + " ");
            int c = a + b;
            a = b;
            b = c;
        }
    }

    static int recursion(int n) {
        if (n <= 1)
            return n;

        return recursion(n - 1) + recursion(n - 2);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of terms: ");
        int n = sc.nextInt();

        System.out.println("Using Iteration:");
        iteration(n);

        System.out.println("\nUsing Recursion:");

        for (int i = 0; i < n; i++) {
            System.out.print(recursion(i) + " ");
        }

        sc.close();
    }
}