import java.util.Arrays;
import java.util.Scanner;

public class TextProcessor {

    public static String cleanInput(String input) {
        if (input == null || input.isEmpty()) {
            return "";
        }
        return input.trim().replaceAll("\\s+", " ");
    }

    public static void analyzeText(String text) {
        if (text.isEmpty()) {
            System.out.println("No text to analyze.");
            return;
        }

        String[] words = text.split("\\s+");
        String[] sentences = text.split("[.!?]");

        System.out.println("\n--- TEXT ANALYSIS ---");
        System.out.println("Character Count: " + text.length());
        System.out.println("Word Count: " + words.length);
        System.out.println("Sentence Count: " + (sentences.length > 0 ? sentences.length : 1));
        System.out.println("--------------------");
    }

    public static String[] getWordsSorted(String text) {
        String[] words = text.replaceAll("[^a-zA-Z ]", "").toLowerCase().split("\\s+");
        Arrays.sort(words);
        return words;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== TEXT PROCESSOR ===");

        System.out.println("Please enter a paragraph of text:");
        String userInput = scanner.nextLine();

        String cleanedText = cleanInput(userInput);
        System.out.println("\nCleaned Text: " + cleanedText);

        analyzeText(cleanedText);

        String[] sortedWords = getWordsSorted(cleanedText);
        System.out.println("Words in alphabetical order: ");
        System.out.println(Arrays.toString(sortedWords));

        System.out.println("\n--- WORD SEARCH ---");
        while (true) {
            System.out.print("Enter a word to search for (or type 'exit' to quit): ");
            String searchTerm = scanner.nextLine();

            if (searchTerm.equalsIgnoreCase("exit")) {
                break;
            }

            if (cleanedText.toLowerCase().contains(searchTerm.toLowerCase())) {
                System.out.println("-> '" + searchTerm + "' was FOUND in the text.");
            } else {
                System.out.println("-> '" + searchTerm + "' was NOT FOUND in the text.");
            }
        }

        System.out.println("\nThank you for using the Text Processor!");
        scanner.close();
    }
}