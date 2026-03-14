# Valid Parentheses (Java)

## Problem Description
Given a string `s` containing only bracket characters, determine whether the input is valid.

A string is valid if:
- Every opening bracket has a corresponding closing bracket.
- Brackets close in the correct order.
- Every closing bracket matches the most recent unmatched opening bracket.

Method signature:

```java
public boolean isValid(String s)
```

## Example Input / Output
**Example 1**

**Input:** `"({[]})"`  
**Output:** `true`

**Example 2**

**Input:** `"({)"`  
**Output:** `false`

## Approach Explanation (Stack-Based Validation)
Use a `Stack<Character>` to track opening brackets as the string is scanned from left to right.

When an opening bracket is found, push it onto the stack.  
When a closing bracket is found, the top of the stack must contain the matching opening bracket. If the stack is empty or the pair does not match, the string is invalid immediately.

At the end of traversal, the stack must be empty for the string to be valid.

## Algorithm Steps
1. Create an empty `Stack<Character>`.
2. Traverse the string character by character.
3. If the current character is `'('`, `'{'`, or `'['`, push it onto the stack.
4. If the current character is a closing bracket, first check whether the stack is empty.
5. If the stack is empty, return `false`.
6. Pop the top element and verify it matches the expected opening bracket.
7. If any bracket pair does not match, return `false`.
8. After processing all characters, return `true` only if the stack is empty.

## Code Implementation
```java
public boolean isValid(String s) {
    Stack<Character> stack = new Stack<>();

    for (char ch : s.toCharArray()) {
        if (ch == '(' || ch == '{' || ch == '[') {
            stack.push(ch);
        } else {
            if (stack.isEmpty()) {
                return false;
            }

            char top = stack.pop();

            if ((ch == ')' && top != '(') ||
                (ch == '}' && top != '{') ||
                (ch == ']' && top != '[')) {
                return false;
            }
        }
    }

    return stack.isEmpty();
}
```

## Time & Space Complexity
- **Time Complexity:** `O(n)`
- **Space Complexity:** `O(n)`

## Edge Cases Considered
- Empty string `""` -> valid because no brackets remain unmatched
- Single opening bracket `"("` -> invalid
- Single closing bracket `")"` -> invalid
- Properly nested brackets like `"({[]})"` -> valid
- Incorrect order like `"([)]"` -> invalid
- Remaining unmatched opening brackets like `"((("` -> invalid

## Follow-up Discussion
### How would you solve this without using `Stack` class?
Use `ArrayDeque<Character>` as a stack replacement. It is generally preferred in Java for stack behavior because it avoids the legacy overhead of `Stack`.

### What if the input contains other characters besides brackets?
Define the rule explicitly:
- Ignore non-bracket characters if they are not relevant.
- Return `false` if the input is expected to contain brackets only.

The implementation should be adjusted based on the problem contract.

### How would you extend this to validate HTML/XML tags?
Tokenize tags instead of characters, push opening tags onto a stack, and verify each closing tag matches the most recent opening tag. Self-closing tags would need separate handling.

### What if the input string is extremely large?
Process it in a single pass as done here, avoid unnecessary copies where possible, and prefer memory-efficient structures like `ArrayDeque`. For streaming input, validate incrementally while preserving stack state.

## How to Build and Run (Maven Commands)
Use standard Maven commands from the project root:

```bash
mvn clean compile
mvn test
```

If an executable entry point is added later, it can be run with:

```bash
mvn exec:java -Dexec.mainClass="com.example.App"
```

## Project Structure Overview
Typical Maven layout:

```text
valid-parentheses/
├── pom.xml
├── README.md
└── src
    ├── main
    │   └── java
    │       └── ... (solution classes)
    └── test
        └── java
            └── ... (unit tests)
```
