import java.util.Stack;

/**
 * Utility class for validating bracket sequences using a stack.
 */
public class ValidParentheses {

    /**
     * Validates whether the given bracket string is balanced and properly nested.
     *
     * @param s the input string containing bracket characters
     * @return {@code true} if the input is valid, otherwise {@code false}
     * @throws IllegalArgumentException if input is {@code null}
     */
    public boolean isValid(String s) {
        validateNotNull(s);

        Stack<Character> stack = new Stack<>();

        for (char ch : s.toCharArray()) {
            if (ch == '(' || ch == '{' || ch == '[') {
                stack.push(ch);
                continue;
            }

            if (ch != ')' && ch != '}' && ch != ']') {
                throw new IllegalArgumentException("Input must contain only bracket characters.");
            }

            if (stack.isEmpty()) {
                return false;
            }

            char top = stack.pop();
            if ((ch == ')' && top != '(')
                    || (ch == '}' && top != '{')
                    || (ch == ']' && top != '[')) {
                return false;
            }
        }

        return stack.isEmpty();
    }

    private static void validateNotNull(String input) {
        if (input == null) {
            throw new IllegalArgumentException("Input must not be null.");
        }
    }
}
