public class MaximumSubarray {
    public int maxSubArray(int[] a) {
        int m = a[0];
        int s = a[0];
        
        for (int k = 1; k < a.length; k++) {
            s = Math.max(a[k], s + a[k]);
            m = Math.max(m, s);
        }
        
        return m;
    }
}
