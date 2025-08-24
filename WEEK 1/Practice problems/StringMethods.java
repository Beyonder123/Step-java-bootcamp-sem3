import java.util.Scanner;

public class StringMethods {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your full name (e.g., Ada Lovelace): ");
        String fullName = scanner.nextLine();

        System.out.print("Enter your favorite programming language: ");
        String language = scanner.nextLine();

        System.out.print("Describe your programming experience in one sentence: ");
        String sentence = scanner.nextLine();

        int firstSpaceIndex = fullName.indexOf(' ');
        String firstName = fullName.substring(0, firstSpaceIndex);
        String lastName = fullName.substring(firstSpaceIndex + 1);

        int charCount = sentence.replace(" ", "").length();

        String upperCaseLanguage = language.toUpperCase();

        System.out.println("\n--- USER PROFILE SUMMARY ---");
        System.out.println("First Name: " + firstName);
        System.out.println("Last Name: " + lastName);
        System.out.println("Favorite Language: " + upperCaseLanguage);
        System.out.println("Experience Sentence Character Count (no spaces): " + charCount);
        System.out.println("--------------------------");

        scanner.close();
    }
}