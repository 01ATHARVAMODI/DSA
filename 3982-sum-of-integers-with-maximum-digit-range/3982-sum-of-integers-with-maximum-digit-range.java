class Solution {
    public int maxDigitRange(int[] nums) {
        int ans = 0, mx = 0;

        for (int x : nums) {
            int mn = 10, ma = 0;

            for (int y = x; y > 0; y /= 10) {
                int d = y % 10;
                mn = Math.min(mn, d);
                ma = Math.max(ma, d);
            }

            int range = ma - mn;

            if (range > mx) {
                mx = range;
                ans = x;
            } else if (range == mx) {
                ans += x;
            }
        }

        return ans;
    }
}