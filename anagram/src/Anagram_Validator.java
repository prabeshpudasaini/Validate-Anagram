import java.util.Arrays;

public class Anagram_Validator {
    public static boolean areAnagrams(String str1, String str2) {

        // If lengths must be same to be anagrams
        if (str1.length() != str2.length()) {
            return false;
        }

        // Convert strings to char arrays
        char[] arr1 = str1.toCharArray();
        char[] arr2 = str2.toCharArray();

        // Sort the arrays
        // Time Complexity is O(n log n)
        Arrays.sort(arr1);
        Arrays.sort(arr2);

        // Compare and return sorted arrays
        // Time Complexity is O(n)
        return Arrays.equals(arr1, arr2);
    }

    public static void main(String[] args) {
        String str1 = "listen";
        String str2 = "silent";

        if (areAnagrams(str1, str2)) {
            System.out.println(str1 + " and " + str2 + " are anagrams.");
        } else {
            System.out.println(str1 + " and " + str2 + " are NOT anagrams.");
        }
    }
}
