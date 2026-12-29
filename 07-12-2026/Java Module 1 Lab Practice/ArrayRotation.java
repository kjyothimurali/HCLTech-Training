import java.util.Scanner;
import java.util.Arrays;

public class ArrayRotation {

    public static void reverse(int[] arr, int start, int end) {
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;

            start++;
            end--;
        }
    }

    public static void leftRotate(int[] arr, int k) {
        int n = arr.length;
        k = k % n;

        reverse(arr, 0, k - 1);
        reverse(arr, k, n - 1);
        reverse(arr, 0, n - 1);
    }

    public static void rightRotate(int[] arr, int k) {
        int n = arr.length;
        k = k % n;

        reverse(arr, 0, n - 1);
        reverse(arr, 0, k - 1);
        reverse(arr, k, n - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Invalid array size.");
            sc.close();
            return;
        }

        int[] arr = new int[n];

        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter K value: ");
        int k = sc.nextInt();

        if (k < 0) {
            System.out.println("Invalid K value.");
            sc.close();
            return;
        }

        System.out.println("1. Left Rotation");
        System.out.println("2. Right Rotation");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        System.out.println("Original Array: " + Arrays.toString(arr));

        if (choice == 1) {
            leftRotate(arr, k);
            System.out.println("Left Rotated Array: " + Arrays.toString(arr));
        } else if (choice == 2) {
            rightRotate(arr, k);
            System.out.println("Right Rotated Array: " + Arrays.toString(arr));
        } else {
            System.out.println("Invalid choice.");
        }

        sc.close();
    }
}