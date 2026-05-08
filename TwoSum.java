import java.util.HashMap;
import java.util.Map;

public class TwoSum {
    public int[] twoSum(int[] a, int v) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int k = 0; k < a.length; k++) {
            int comp = v - a[k];
            if (map.containsKey(comp)) {
                return new int[] { map.get(comp), k };
            }
            map.put(a[k], k);
        }
        return new int[] {};
    }
}
