import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ThreeSum {
    public List<List<Integer>> threeSum(int[] a) {
        Arrays.sort(a);
        List<List<Integer>> out = new ArrayList<>();
        
        for (int k = 0; k < a.length - 2; k++) {
            if (k == 0 || (k > 0 && a[k] != a[k - 1])) {
                int p = k + 1, q = a.length - 1, s = 0 - a[k];
                while (p < q) {
                    if (a[p] + a[q] == s) {
                        out.add(Arrays.asList(a[k], a[p], a[q]));
                        while (p < q && a[p] == a[p + 1]) p++;
                        while (p < q && a[q] == a[q - 1]) q--;
                        p++; q--;
                    } else if (a[p] + a[q] < s) {
                        p++;
                    } else {
                        q--;
                    }
                }
            }
        }
        return out;
    }
}
