import java.util.Stack;

public class ImplementQueueUsingStacks {
    private Stack<Integer> p1;
    private Stack<Integer> p2;

    public ImplementQueueUsingStacks() {
        p1 = new Stack<>();
        p2 = new Stack<>();
    }
    
    public void push(int k) {
        p1.push(k);
    }
    
    public int pop() {
        if (p2.isEmpty()) {
            while (!p1.isEmpty()) {
                p2.push(p1.pop());
            }
        }
        return p2.pop();
    }
    
    public int peek() {
        if (p2.isEmpty()) {
            while (!p1.isEmpty()) {
                p2.push(p1.pop());
            }
        }
        return p2.peek();
    }
    
    public boolean empty() {
        return p1.isEmpty() && p2.isEmpty();
    }
}
