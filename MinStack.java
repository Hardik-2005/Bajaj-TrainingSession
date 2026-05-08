import java.util.Stack;

public class MinStack {
    private Stack<Integer> a;
    private Stack<Integer> b;

    public MinStack() {
        a = new Stack<>();
        b = new Stack<>();
    }
    
    public void push(int v) {
        a.push(v);
        if (b.isEmpty() || v <= b.peek()) {
            b.push(v);
        }
    }
    
    public void pop() {
        if (a.pop().equals(b.peek())) {
            b.pop();
        }
    }
    
    public int top() {
        return a.peek();
    }
    
    public int getMin() {
        return b.peek();
    }
}
