import java.util.HashSet;

// A small helper class to return two things
class Result {
    int maxLength;
    HashSet<Character> uniqueChars;

    Result(int maxLength, HashSet<Character> uniqueChars) {
        this.maxLength = maxLength;
        this.uniqueChars = uniqueChars;
    }
}

public class LongestSubstring {

    // Return both: max substring length + final window set
    public static Result longestUniqueSubstring(String s) {

        // Set to store current window characters
        HashSet<Character> windowSet = new HashSet<>();

        int leftPointer = 0;        // Left boundary of sliding window
        int maxLength = 0;          // Track the longest unique substring
    
        // Expand window using right pointer
        for (int rightPointer = 0; rightPointer < s.length(); rightPointer++) {

            char currentChar = s.charAt(rightPointer);

            // If character is already inside window, shrink from the left
            while (windowSet.contains(currentChar)) {
                windowSet.remove(s.charAt(leftPointer));
                leftPointer++;
            }

            // Add new character
            windowSet.add(currentChar);

            // Calculate window length
            int currentWindowLength = rightPointer - leftPointer + 1;

            // Update maximum if current window is bigger
            if (currentWindowLength > maxLength) {
                maxLength = currentWindowLength;
            }
        }

        // Return result object containing both values
        return new Result(maxLength, windowSet);
    }

    public static void main(String[] args) {

        String s = "abcabcbb";

        Result result = longestUniqueSubstring(s);

        System.out.println("Longest Substring Length: " + result.maxLength);
        System.out.println("Characters currently in window set: " + result.uniqueChars);
    }
}
