public class StringManipulation {
    public static void main(String[] args) {
        System.out.println("--- 1. String Creation ---");
        String s1 = "Java Programming";
        System.out.println("Literal:         \"" + s1 + "\"");

        String s2 = new String("Java Programming");
        System.out.println("new Keyword:     \"" + s2 + "\"");

        char[] chars = {'J', 'a', 'v', 'a', ' ', 'P', 'r', 'o', 'g', 'r', 'a', 'm', 'm', 'i', 'n', 'g'};
        String s3 = new String(chars);
        System.out.println("Character Array: \"" + s3 + "\"");

        System.out.println("\n--- 2. String Comparison ---");
        System.out.println("Comparing literal (s1) and new object (s2):");
        System.out.println("s1 == s2 is " + (s1 == s2));
        System.out.println("s1.equals(s2) is " + s1.equals(s2));

        System.out.println("\nExplanation:");
        System.out.println("-> '==' checks if two variables point to the exact same object in memory.");
        System.out.println("-> '.equals()' checks if the character sequences within the objects are the same.");

        System.out.println("\n--- 3. String with Escape Sequences ---");
        String formattedString = "Programming Quote:\n\t\"Code is poetry\" - Unknown\nPath: C:\\Java\\Projects";
        System.out.println(formattedString);
    }
}	