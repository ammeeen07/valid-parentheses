import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ValidParenthesesTest {

    private final ValidParentheses validParentheses = new ValidParentheses();

    @Test
    @DisplayName("Should return true for properly nested brackets")
    void shouldReturnTrueForProperlyNestedBrackets() {
        assertTrue(validParentheses.isValid("({[]})"));
    }

    @Test
    @DisplayName("Should return false for mismatched brackets")
    void shouldReturnFalseForMismatchedBrackets() {
        assertFalse(validParentheses.isValid("({)"));
    }

    @Test
    @DisplayName("Should return true for empty string")
    void shouldReturnTrueForEmptyString() {
        assertTrue(validParentheses.isValid(""));
    }

    @Test
    @DisplayName("Should return false for closing bracket without opener")
    void shouldReturnFalseForClosingBracketWithoutOpener() {
        assertFalse(validParentheses.isValid("]"));
    }

    @Test
    @DisplayName("Should return false when opening brackets remain")
    void shouldReturnFalseWhenOpeningBracketsRemain() {
        assertFalse(validParentheses.isValid("((("));
    }

    @Test
    @DisplayName("Should return false for incorrect nesting order")
    void shouldReturnFalseForIncorrectNestingOrder() {
        assertFalse(validParentheses.isValid("([)]"));
    }

    @Test
    @DisplayName("Should return true for sequential valid bracket groups")
    void shouldReturnTrueForSequentialValidBracketGroups() {
        assertTrue(validParentheses.isValid("()[]{}"));
    }

    @Test
    @DisplayName("Should throw exception for null input")
    void shouldThrowExceptionForNullInput() {
        assertThrows(IllegalArgumentException.class, () -> validParentheses.isValid(null));
    }

    @Test
    @DisplayName("Should throw exception for non-bracket characters")
    void shouldThrowExceptionForNonBracketCharacters() {
        assertThrows(IllegalArgumentException.class, () -> validParentheses.isValid("(a)"));
    }

    @Test
    @DisplayName("Should handle large balanced input efficiently")
    void shouldHandleLargeBalancedInputEfficiently() {
        int pairCount = 100_000;
        StringBuilder builder = new StringBuilder(pairCount * 2);
        for (int i = 0; i < pairCount; i++) {
            builder.append('(');
        }
        for (int i = 0; i < pairCount; i++) {
            builder.append(')');
        }

        assertTrue(validParentheses.isValid(builder.toString()));
    }
}
