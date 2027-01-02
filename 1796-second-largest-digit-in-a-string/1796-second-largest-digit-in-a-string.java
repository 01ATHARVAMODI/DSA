class Solution {
    public int secondHighest(String s) {
        int max = -1, second = -1;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (Character.isDigit(c)) {
                int d = c - '0';

                if (d > max) {
                    second = max;
                    max = d;
                } else if (d < max && d > second) {
                    second = d;
                }
            }
        }

        return second;
    }
}