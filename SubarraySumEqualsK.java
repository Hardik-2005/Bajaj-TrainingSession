import java.util.HashMap;

public class SubarraySumEqualsK {
    public int subarraySum(int[] a, int v) {
        int c = 0, s = 0;
        HashMap<Integer, Integer> m = new HashMap<>();
        m.put(0, 1);
        for (int k = 0; k < a.length; k++) {
            s += a[k];
            if (m.containsKey(s - v))
                c += m.get(s - v);
            m.put(s, m.getOrDefault(s, 0) + 1);
        }
        return c;
    }
}
