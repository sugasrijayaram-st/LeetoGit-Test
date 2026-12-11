class Solution {
    public int maxProfit(int[] prices) {

        int p = 0;
        int min = prices[0];

        for (int i : prices) {

            min = Math.min(min, i);

            p = Math.max(p, i - min);

        }

        return p;

    }
}