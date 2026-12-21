class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        if(n == 1) return nums[0];
        else if(n == 2) return Math.max(nums[0], nums[1]);
        return Math.max(dfs(nums, 1, n), dfs(nums, 0, n-1));
    }

    private int dfs(int[] nums, int start, int end) {
        int minusonevalue = 0;
        int minustwovalue = 0;
        for(int i = start; i < end; i ++) {
            int temp = Math.max(minusonevalue, minustwovalue + nums[i]);
            minustwovalue = minusonevalue;
            minusonevalue = temp;
        }
        return minusonevalue;
    }
}
