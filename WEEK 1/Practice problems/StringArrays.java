import java.util.Arrays;

public class StringArrays {

    public static String findLongestName(String[] names) {
        if (names == null || names.length == 0) {
            return "No names provided.";
        }
        String longestName = names[0];
        for (String name : names) {
            if (name.length() > longestName.length()) {
                longestName = name;
            }
        }
        return longestName;
    }

    public static int countNamesStartingWith(String[] names, char letter) {
        int count = 0;
        char targetUpper = Character.toUpperCase(letter);
        for (String name : names) {
            if (Character.toUpperCase(name.charAt(0)) == targetUpper) {
                count++;
            }
        }
        return count;
    }

    public static String[] formatNames(String[] names) {
        String[] formattedNames = new String[names.length];
        for (int i = 0; i < names.length; i++) {
            String[] parts = names[i].split(" ");
            if (parts.length == 2) {
                formattedNames[i] = parts[1] + ", " + parts[0];
            } else {
                formattedNames[i] = names[i];
            }
        }
        return formattedNames;
    }

    public static void main(String[] args) {
        String[] students = {"John Smith", "Alice Johnson", "Bob Brown", "Carol Davis", "David Wilson"};

        System.out.println("--- Student Roster Analysis ---");

        String longest = findLongestName(students);
        System.out.println("Longest name: " + longest);

        char letterToCount = 'A';
        int count = countNamesStartingWith(students, letterToCount);
        System.out.println("Names starting with '" + letterToCount + "': " + count);

        String[] formatted = formatNames(students);
        System.out.println("Formatted names (Last, First): " + Arrays.toString(formatted));
    }
}