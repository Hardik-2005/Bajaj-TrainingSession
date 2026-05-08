import java.util.Stack;

public class NextGreaterElement {
    public int[] nextGreaterElement(int[] a, int[] b) {
        int[] out = new int[a.length];
        Stack<Integer> s = new Stack<>();
        java.util.Map<Integer, Integer> m = new java.util.HashMap<>();
        
        for (int v : b) {
            while (!s.isEmpty() && v > s.peek()) {
                m.put(s.pop(), v);
            }
            s.push(v);
        }
        
        for (int k = 0; k < a.length; k++) {
            out[k] = m.getOrDefault(a[k], -1);
        }
        return out;
    }
}
