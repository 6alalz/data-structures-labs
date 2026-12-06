/**
 * CSCE 281 Data Structure - Lab 5: Stacks
 * Part D: Stack applications. Use your LinkedStack in every method.
 *
 * Your stack stores int, but a char can be pushed directly:  s.push(c);
 * and read back with a cast:                                  char c = (char) s.pop();
 *
 * Do NOT change method names, parameters or return types.
 */
public class StackApps {

    // D1
    public static String reverse(String text) {
        LinkedStack s = new LinkedStack();
        for (int i = 0; i < text.length(); i++) {
            s.push(text.charAt(i));
        }
        String result = "";
        while (!s.isEmpty()) {
            result += (char) s.pop();
        }
        return result;
    }

    // D2
    public static boolean isBalanced(String expr) {
        LinkedStack s = new LinkedStack();
        for (int i = 0; i < expr.length(); i++) {
            char c = expr.charAt(i);
            if (c == '(' || c == '[' || c == '{') {
                s.push(c);
            } else if (c == ')' || c == ']' || c == '}') {
                if (s.isEmpty()) {
                    return false;
                }
                char open = (char) s.pop();
                if ((c == ')' && open != '(') ||
                        (c == ']' && open != '[') ||
                        (c == '}' && open != '{')) {
                    return false;
                }
            }
        }
        return s.isEmpty();
    }

    // D3
    public static int evaluatePostfix(String expr) {
        LinkedStack s = new LinkedStack();
        for (int i = 0; i < expr.length(); i++) {
            char c = expr.charAt(i);
            if (c == ' ') {
                continue;
            }
            if (c >= '0' && c <= '9') {
                s.push(c - '0');
            } else {
                int right = s.pop();
                int left = s.pop();
                int result = 0;
                if (c == '+') result = left + right;
                else if (c == '-') result = left - right;
                else if (c == '*') result = left * right;
                else if (c == '/') result = left / right;
                s.push(result);
            }
        }
        return s.pop();
    }

    public static void main(String[] args) {
        System.out.println(reverse("stack"));
        System.out.println(isBalanced("{[a+b]*(c)}"));
        System.out.println(evaluatePostfix("2 3 4 * +"));
    }
}
