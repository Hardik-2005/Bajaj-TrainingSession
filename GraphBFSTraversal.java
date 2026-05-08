import java.util.LinkedList;
import java.util.Queue;
import java.util.List;
import java.util.ArrayList;

public class GraphBFSTraversal {
    public List<Integer> bfs(int v, List<List<Integer>> lis) {
        List<Integer> out = new ArrayList<>();
        boolean[] v1 = new boolean[v];
        Queue<Integer> x = new LinkedList<>();
        
        x.add(0);
        v1[0] = true;
        
        while (!x.isEmpty()) {
            Integer m = x.poll();
            out.add(m);
            
            for (Integer p : lis.get(m)) {
                if (!v1[p]) {
                    v1[p] = true;
                    x.add(p);
                }
            }
        }
        return out;
    }
}
