class Solution {
    public int secondsBetweenTimes(String startTime, String endTime) {
        int s = getSeconds(startTime);
        int e = getSeconds(endTime);

        return e - s;
    }

    int getSeconds(String t) {
        int h = Integer.parseInt(t.substring(0, 2));
        int m = Integer.parseInt(t.substring(3, 5));
        int sec = Integer.parseInt(t.substring(6, 8));

        return h * 3600 + m * 60 + sec;
    }
}