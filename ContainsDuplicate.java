import java.util.HashSet;

public class ContainsDuplicate {
    public boolean containsDuplicate(int[] a) {
        HashSet<Integer> h = new HashSet<>();
        for (int v : a) {
            if (h.contains(v)) {
                return true;
            }
            h.add(v);
        }
        return false;
    }
}
