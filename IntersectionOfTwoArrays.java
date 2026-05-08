import java.util.HashSet;
import java.util.Set;

public class IntersectionOfTwoArrays {
    public int[] intersection(int[] a, int[] b) {
        Set<Integer> p = new HashSet<>();
        for (int k : a) {
            p.add(k);
        }
        Set<Integer> q = new HashSet<>();
        for (int m : b) {
            if (p.contains(m)) {
                q.add(m);
            }
        }
        int[] out = new int[q.size()];
        int x = 0;
        for (int y : q) {
            out[x++] = y;
        }
        return out;
    }
}
