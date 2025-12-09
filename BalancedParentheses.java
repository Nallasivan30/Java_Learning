import java.util.Stack;

public class BalancedParentheses {

    // Method to check if parentheses are balanced
    public static boolean isBalanced(String s) {
        Stack<Character> stack = new Stack<>();

        // Traverse each character in the string
        for (char ch : s.toCharArray()) {

            // If opening bracket  push to stack
            if (ch == '(' || ch == '{' || ch == '[') {
                stack.push(ch);
            }
            // If closing bracket  check match
            else if (ch == ')' || ch == '}' || ch == ']') {
                // Stack must not be empty
                if (stack.isEmpty()) return false;

                char top = stack.pop();

                // Check matching pairs
                if (!isMatching(top, ch)) return false;
            }
        }

        // Stack must be empty at end
        return stack.isEmpty();
    }

    // Helper to match opening  closing brackets
    private static boolean isMatching(char open, char close) {
        return (open == '(' && close == ')') ||
               (open == '{' && close == '}') ||
               (open == '[' && close == ']');
    }

    // Test
    public static void main(String[] args) {
        String test = "{[()]}";
        System.out.println(test + " is balanced? " + isBalanced(test));
    }
}
