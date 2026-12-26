import java.util.ArrayDeque;
import java.util.Deque;

// Section 3.6: infix -> postfix with an operator stack, then evaluate the postfix with a value stack
public class StackApplications {

    static int precedence(char op) { return switch (op) { case '+', '-' -> 1; case '*', '/' -> 2; case '^' -> 3; default -> 0; }; }

    static String toPostfix(String infix, boolean trace) {
        StringBuilder out = new StringBuilder();
        Deque<Character> ops = new ArrayDeque<>();
        if (trace) System.out.printf("%-6s %-12s %s%n", "token", "op stack", "postfix");
        for (char c : infix.replace(" ", "").toCharArray()) {
            if (Character.isLetterOrDigit(c)) {
                out.append(c);
            } else if (c == '(') {
                ops.push(c);
            } else if (c == ')') {
                while (ops.peek() != '(') out.append(ops.pop());
                ops.pop();                                     // drop '('
            } else {
                while (!ops.isEmpty() && ops.peek() != '(' && precedence(ops.peek()) >= precedence(c) && c != '^') {
                    out.append(ops.pop());
                }
                ops.push(c);
            }
            if (trace) System.out.printf("%-6s %-12s %s%n", c, stackText(ops), out);
        }
        while (!ops.isEmpty()) out.append(ops.pop());
        if (trace) System.out.printf("%-6s %-12s %s%n", "end", "", out);
        return out.toString();
    }

    static String stackText(Deque<Character> ops) {
        StringBuilder sb = new StringBuilder();
        ops.descendingIterator().forEachRemaining(sb::append);    // bottom ... top
        return sb.toString();
    }

    static int evaluate(String postfix, boolean trace) {
        Deque<Integer> values = new ArrayDeque<>();
        for (char c : postfix.toCharArray()) {
            if (Character.isDigit(c)) {
                values.push(c - '0');
            } else {
                int b = values.pop(), a = values.pop();             // order matters for - and /
                int r = switch (c) { case '+' -> a + b; case '-' -> a - b; case '*' -> a * b; case '/' -> a / b;
                                     default -> (int) Math.pow(a, b); };
                if (trace) System.out.println("  " + a + " " + c + " " + b + " = " + r);
                values.push(r);
            }
        }
        return values.pop();
    }

    public static void main(String[] args) {
        System.out.println("A + B * C   -> " + toPostfix("A + B * C", false));
        System.out.println("(A + B) * C -> " + toPostfix("(A + B) * C", false));
        System.out.println();
        String p = toPostfix("2 * (3 + 4) - 5", true);
        System.out.println("evaluate " + p + ":");
        System.out.println("result = " + evaluate(p, true));
    }
}
