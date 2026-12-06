class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Stack<Integer>> map = new HashMap<>();
        Map<Integer, Integer> in = new HashMap<>();
        Map<Integer, Integer> out = new HashMap<>();

        for (int[] p : pairs) {
            map.putIfAbsent(p[0], new Stack<>());
            map.get(p[0]).push(p[1]);

            out.put(p[0], out.getOrDefault(p[0], 0) + 1);
            in.put(p[1], in.getOrDefault(p[1], 0) + 1);
        }

        int start = pairs[0][0];

        for (int x : out.keySet()) {
            if (out.getOrDefault(x, 0) - in.getOrDefault(x, 0) == 1) {
                start = x;
                break;
            }
        }

        List<Integer> path = new ArrayList<>();
        dfs(start, map, path);

        int n = pairs.length;
        int[][] ans = new int[n][2];

        for (int i = 0; i < n; i++) {
            ans[i][0] = path.get(n - i);
            ans[i][1] = path.get(n - i - 1);
        }

        return ans;
    }

    void dfs(int u, Map<Integer, Stack<Integer>> map, List<Integer> path) {
        Stack<Integer> st = map.get(u);

        while (st != null && !st.isEmpty()) {
            dfs(st.pop(), map, path);
        }

        path.add(u);
    }
}