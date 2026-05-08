import java.util.ArrayList;
import java.util.Collections;

public class LeadersInArray {
    public ArrayList<Integer> leaders(int a[], int k) {
        ArrayList<Integer> out = new ArrayList<>();
        int m = a[k - 1];
        out.add(m);
        
        for (int x = k - 2; x >= 0; x--) {
            if (a[x] >= m) {
                m = a[x];
                out.add(m);
            }
        }
        Collections.reverse(out);
        return out;
    }
}
