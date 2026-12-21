class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int l = 1;
        int r = 0;
        for(int p : piles) {
            if(p > r) r = p;
        }
        int res = r;
        while(l <= r) {
            int m = (l + r)/2;
            long totaltime = 0;
            for(int p : piles) {
                totaltime += Math.ceil((double)p / m);
            }
            if(totaltime <= h) {
                res = m;
                r = m - 1;
            }
            else l = m + 1;
        }
        return res;
    }
}
