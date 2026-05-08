import java.util.List;
import java.util.HashSet;
import java.util.Set;

public class WordBreak {
    public boolean wordBreak(String str, List<String> list) {
        Set<String> set = new HashSet<>(list);
        boolean[] out = new boolean[str.length() + 1];
        out[0] = true;
        for (int p = 1; p <= str.length(); p++) {
            for (int q = 0; q < p; q++) {
                if (out[q] && set.contains(str.substring(q, p))) {
                    out[p] = true;
                    break;
                }
            }
        }
        return out[str.length()];
    }
}
