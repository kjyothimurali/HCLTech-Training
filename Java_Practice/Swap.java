class SwapTest {
    <T> void swap(T[] arr, int i, int j) {
        T temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

}
public class Swap {
    public static void main(String[] args) {
        SwapTest swap = new SwapTest();
        Integer[] intArr = {1, 2, 3, 4, 5};
        System.out.println("Before swapping: " + java.util.Arrays.toString(intArr));
        swap.swap(intArr, 1, 3);
        System.out.println("After swapping: " + java.util.Arrays.toString(intArr));

        String[] strArr = {"A", "B", "C", "D"};
        System.out.println("Before swapping: " + java.util.Arrays.toString(strArr));
        swap.swap(strArr, 0, 2);
        System.out.println("After swapping: " + java.util.Arrays.toString(strArr));
    }
}
