public class LongestWord {
    public static String findLongestWord(String sentence) {
        // Split on spaces
        String[] words = sentence.split(" ");

        String longest = "";
        for (String word : words) {
            if (word.length() > longest.length()) {
                longest = word;
            }
        }

        return longest;
    }

    public static void main(String[] args) {
        String sentence = "The quick brownd fox jumps over the lazy dog";
        System.out.println(findLongestWord(sentence)); 
        // Output: jumps
    }
}
