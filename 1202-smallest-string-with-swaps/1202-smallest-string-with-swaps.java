class Solution {
    private int[] p;

    private int find(int x) {
        while (p[x] != x) {
            p[x] = p[p[x]];
            x = p[x];
        }
        return x;
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        p = new int[n];
        for (int i = 0; i < n; i++) p[i] = i;
        for (List<Integer> e : pairs) {
            int a = find(e.get(0)), b = find(e.get(1));
            if (a != b) p[a] = b;
        }

        int[] root = new int[n];
        int[] cnt = new int[n + 1];
        long[] keys = new long[n];
        for (int i = 0; i < n; i++) {
            root[i] = find(i);
            keys[i] = (long) root[i] * 32 + (s.charAt(i) - 'a');
            cnt[root[i] + 1]++;
        }
        java.util.Arrays.sort(keys);
        for (int r = 0; r < n; r++) cnt[r + 1] += cnt[r];

        char[] res = new char[n];
        for (int i = 0; i < n; i++) {
            res[i] = (char) ('a' + (keys[cnt[root[i]]++] & 31));
        }
        return new String(res);
    }
}