import java.util.Stack;

public class ValidParentheses {
    public boolean isValid(String str) {
        Stack<Character> s = new Stack<>();
        for (char x : str.toCharArray()) {
            if (x == '(' || x == '{' || x == '[') {
                s.push(x);
            } else {
                if (s.isEmpty()) return false;
                char t = s.pop();
                if (x == ')' && t != '(') return false;
                if (x == '}' && t != '{') return false;
                if (x == ']' && t != '[') return false;
            }
        }
        return s.isEmpty();
    }
}
