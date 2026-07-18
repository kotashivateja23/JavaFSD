import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class WordFrequency {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Create HashMap
        HashMap<String, Integer> wordCount = new HashMap<>();

        // Input
        System.out.println("Enter a sentence:");
        String input = sc.nextLine();

        // Split sentence into words
        String[] words = input.split(" ");

        // Count frequency
        for (String word : words) {

            if (wordCount.containsKey(word)) {
                wordCount.put(word, wordCount.get(word) + 1);
            } else {
                wordCount.put(word, 1);
            }
        }

        // Display Result
        System.out.println("\nWord Frequencies:");

        for (Map.Entry<String, Integer> entry : wordCount.entrySet()) {

            System.out.println(entry.getKey() + " = " + entry.getValue());

        }

        sc.close();
    }
}