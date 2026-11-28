class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int[] cnt = new int[n + 1];
        long pmin = Long.MAX_VALUE;
        for (int[] it : items) {
            cnt[it[0]]++;
            pmin = Math.min(pmin, it[1]);
        }
        int[] mult = new int[n + 1];
        for (int d = 1; d <= n; d++)
            for (int m = d; m <= n; m += d) mult[d] += cnt[m];

        long[] keys = new long[n];
        int k = 0;
        for (int i = 0; i < n; i++) {
            int g = mult[items[i][0]] - 1;
            if (g > 0 && items[i][1] < 2 * pmin) keys[k++] = (long) items[i][1] * 131072L + i;
        }
        java.util.Arrays.sort(keys, 0, k);

        long rem = budget, total = 0;
        for (int t = 0; t < k; t++) {
            int i = (int) (keys[t] % 131072L);
            long p = items[i][1];
            int g = mult[items[i][0]] - 1;
            long c = Math.min((long) g, rem / p);
            rem -= c * p;
            total += 2 * c;
        }
        total += rem / pmin;
        return (int) total;
    }
}