public class BestTimeToBuyAndSellStock {
    public int maxProfit(int[] arr) {
        int a = Integer.MAX_VALUE;
        int b = 0;
        for (int x : arr) {
            if (x < a) {
                a = x;
            } else if (x - a > b) {
                b = x - a;
            }
        }
        return b;
    }
}
