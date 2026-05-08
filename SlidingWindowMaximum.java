import java.util.ArrayDeque;
import java.util.Deque;

public class SlidingWindowMaximum {
    public int[] maxSlidingWindow(int[] a, int v) {
        if (a == null || v <= 0) {
            return new int[0];
        }
        int k = a.length;
        int[] res = new int[k - v + 1];
        int p = 0;
        Deque<Integer> q = new ArrayDeque<>();
        for (int x = 0; x < a.length; x++) {
            while (!q.isEmpty() && q.peek() < x - v + 1) {
                q.poll();
            }
            while (!q.isEmpty() && a[q.peekLast()] < a[x]) {
                q.pollLast();
            }
            q.offer(x);
            if (x >= v - 1) {
                res[p++] = a[q.peek()];
            }
        }
        return res;
    }
}
