import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Stack;

public class Parenthesis3 {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();

        for (char c : s.toCharArray()) {
            if (c == '(') {
                stack.push(')');
            } else if (c == '{') {
                stack.push('}');
            } else if (c == '[') {
                stack.push(']');
            } else {
                if (stack.isEmpty() || stack.pop() != c) {
                    return false;
                }
            }
        }

        return stack.isEmpty();
    }

    public boolean validParenthesis(String s) {
        Deque<Character> stack = new ArrayDeque<>();

        for (char c : s.toCharArray()) {
            if (c == '(' || c == '{' || c == '[') {
                stack.push(c);
            } else {
                if (stack.isEmpty()) {
                    return false;
                }

                char top = stack.pop();

                if ((c == ')' && top != '(') ||
                        (c == '}' && top != '{') ||
                        (c == ']' && top != '[')) {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        Parenthesis3 solution = new Parenthesis3();
        System.out.println(solution.isValid("()")); // true
        System.out.println(solution.validParenthesis("()"));

        System.out.println(solution.isValid("()[]{}")); // true
        System.out.println(solution.validParenthesis("()[]{}"));

        System.out.println(solution.isValid("(]")); // false
        System.out.println(solution.validParenthesis("(]"));

        System.out.println(solution.isValid("([)]")); // false
        System.out.println(solution.isValid("{[]}")); // true


    }
}