import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class TopKFrequentElements {
    public int[] topKFrequent(int[] a, int v) {
        if (v == a.length) return a;
        Map<Integer, Integer> map = new HashMap<>();
        for (int x: a) {
            map.put(x, map.getOrDefault(x, 0) + 1);
        }
        PriorityQueue<Integer> p = new PriorityQueue<>(
            (v1, v2) -> map.get(v1) - map.get(v2));
            
        for (int x: map.keySet()) {
            p.add(x);
            if (p.size() > v) p.poll();
        }
        
        int[] out = new int[v];
        for(int x = v - 1; x >= 0; --x) {
            out[x] = p.poll();
        }
        return out;
    }
}
