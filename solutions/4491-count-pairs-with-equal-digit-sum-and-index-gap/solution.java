class Solution {
    public long countPairs(int[] nums, int d) {
        HashMap<Integer, Long> map = new HashMap<>();

        long ans = 0;
        int n = nums.length;

        int gap =Math.max(d, 1);

        for(int j = 0; j < n; j++){
            int i = j - gap;

            if(i >= 0){
                int sum = digitSum(nums[i]);

                map.put(sum, map.getOrDefault(sum, 0L) + 1);
            }
            int currentSum = digitSum(nums[j]);

            ans += map.getOrDefault(currentSum, 0L);
        }
        return ans;
    }
    private int digitSum(int num){
        int sum = 0;
        while(num > 0){
            sum += num % 10;
            num /= 10;
        }
        return sum;
    }
}
