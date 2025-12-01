public class RemoveDupStr {

    public static void main(String[] args) {

        String input = "programming";
        boolean[] visited = new boolean[256];  // ASCII size

        StringBuilder result = new StringBuilder();

        for (char ch : input.toCharArray()) {
            if (!visited[ch]) {    // not seen before
                result.append(ch);
                visited[ch] = true;
            }
        }

        System.out.println("Output: " + result.toString());
    }
}
