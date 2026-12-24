import java.util.Stack;
public class Main {
    public static boolean isValid(String text) {
        Stack<Character> stack = new Stack<>();
        for (char ch : text.toCharArray()) {
            if (ch == '(' || ch == '{' || ch == '[') {
                stack.push(ch);
            } else if (ch == ')' || ch == '}' || ch == ']') {
                if (stack.isEmpty()) {
                    return false;
                }
                char opening = stack.pop();
                if ((ch == ')' && opening != '(') ||
                    (ch == '}' && opening != '{') ||
                    (ch == ']' && opening != '[')) {
                    return false;
                }
            }
        }

        return stack.isEmpty();
    }
    public static void main(String[] args) {
        String input = "{[()]}";
        if (isValid(input)) {
            System.out.println("Brackets are correctly matched");
        } else {
            System.out.println("Brackets are not correctly matched");
        }
    }
}