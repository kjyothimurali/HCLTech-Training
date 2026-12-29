import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class WordFrequency {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        List<String> words = new ArrayList<>();
        HashMap<String, Integer> frequency = new HashMap<>();

        System.out.print("Enter number of words: ");
        int n = sc.nextInt();

        System.out.println("Enter the words:");

        for (int i = 0; i < n; i++) {
            words.add(sc.next());
        }

        for (String word : words) {
            frequency.put(word, frequency.getOrDefault(word, 0) + 1);
        }

        System.out.println("Word Frequency:");

        for (Map.Entry<String, Integer> entry : frequency.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        sc.close();
    }
}