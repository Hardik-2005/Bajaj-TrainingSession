import java.util.ArrayList;

public class SubarrayWithGivenSum {
    public ArrayList<Integer> subarraySum(int[] a, int v, int p) {
        int left = 0;
        int cur = 0;
        ArrayList<Integer> out = new ArrayList<>();
        
        for (int right = 0; right < v; right++) {
            cur += a[right];
            while (cur > p && left < right) {
                cur -= a[left];
                left++;
            }
            if (cur == p) {
                out.add(left + 1);
                out.add(right + 1);
                return out;
            }
        }
        out.add(-1);
        return out;
    }
}
