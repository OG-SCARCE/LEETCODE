class Solution {
    public int longestGoodSubsequence(int[] nums) {
        int n = nums.length;

        boolean[] isPrime = new boolean[n];

        for(int i = 2; i < n; i++){
            isPrime[i] = true;
        }
        for(int i = 2; i * i < n; i++){
            if(isPrime[i]){
                for(int j = i * i; j < n; j += i){
                    isPrime[j] = false;
                }
            }
        }
        int[] dp = new int[n];
        int ans = 1;
        for(int i = 0; i < n; i++){
            dp[i] = 1;

            for(int j = 0; j < i; j++){
                int diff = i - j;

                if(isPrime[diff]){
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }
            ans = Math.max(ans, dp[i]);
        }
        return ans;
    }
}
