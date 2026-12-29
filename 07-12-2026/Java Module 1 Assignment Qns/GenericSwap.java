import java.util.Arrays;

public class GenericSwap {

    static <T> void swap(T[] array, int i, int j) {
        T temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }

    public static void main(String[] args) {
        Integer[] arr = {10, 20, 30, 40, 50};
        String[] names = {"Ramu", "Suresh", "Mahesh"};

        System.out.println("Before Swapping:");
        System.out.println(Arrays.toString(arr));
        System.out.println(Arrays.toString(names));

        swap(arr, 0, 4);
        swap(names, 0, 2);

        System.out.println("After Swapping:");
        System.out.println(Arrays.toString(arr));
        System.out.println(Arrays.toString(names));
    }
}