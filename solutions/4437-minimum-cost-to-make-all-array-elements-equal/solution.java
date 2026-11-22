class Solution {
    public long minCost(int[] nums) {
        int n = nums.length;
        long ans = Long.MAX_VALUE;

        int i = 0;

        while(i < n){
            int j = i;
            while(j + 1 < n && nums[j] == nums[j + 1]){
                j++;
            }

            int len = j - i + 1;

            if (j >= 1 && i <= n - 2){
                long cost = (long) nums[i] * (n - len);
                ans = Math.min(ans, cost);
            }
            i = j + 1;
        }
        return ans == Long.MAX_VALUE ? 0 : ans;
    }
}
