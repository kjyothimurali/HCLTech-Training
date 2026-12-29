import java.util.*;
public class ListRemoveIf {
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20));
        System.out.println("Original list: " + numbers);
        numbers.removeIf(n -> n % 2 == 0);
        System.out.println("List after removing even numbers: " + numbers);
    }
}
