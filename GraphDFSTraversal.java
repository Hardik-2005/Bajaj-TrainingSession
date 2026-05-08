import java.util.ArrayList;
import java.util.List;

public class GraphDFSTraversal {
    public List<Integer> dfsOfGraph(int v, List<List<Integer>> l) {
        boolean[] a = new boolean[v];
        List<Integer> out = new ArrayList<>();
        dfs(0, a, l, out);
        return out;
    }
    
    private void dfs(int cur, boolean[] b, List<List<Integer>> l, List<Integer> out) {
        b[cur] = true;
        out.add(cur);
        
        for (Integer k : l.get(cur)) {
            if (!b[k]) {
                dfs(k, b, l, out);
            }
        }
    }
}
