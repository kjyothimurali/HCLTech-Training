import java.util.Scanner;
import java.util.Arrays;

public class SecondLargestSmallest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        if (n < 2) {
            System.out.println("At least two elements are required.");
            sc.close();
            return;
        }

        int[] arr = new int[n];

        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        Arrays.sort(arr);

        int i = 1;
        int j = n - 2;

        while (i < n && arr[i] == arr[0]) {
            i++;
        }

        while (j >= 0 && arr[j] == arr[n - 1]) {
            j--;
        }

        if (i == n || j < 0) {
            System.out.println("No second largest or smallest element.");
        } else {
            System.out.println("Second Smallest: " + arr[i]);
            System.out.println("Second Largest: " + arr[j]);
        }

        sc.close();
    }
}