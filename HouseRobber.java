public class HouseRobber {
    public int rob(int[] a) {
        if (a == null || a.length == 0) return 0;
        if (a.length == 1) return a[0];
        
        int[] out = new int[a.length];
        out[0] = a[0];
        out[1] = Math.max(a[0], a[1]);
        
        for (int k = 2; k < a.length; k++) {
            out[k] = Math.max(out[k-1], out[k-2] + a[k]);
        }
        
        return out[a.length - 1];
    }
}
