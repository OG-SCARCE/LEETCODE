class Solution {
    public int countSubarrays(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        int count = 0;

        for(int num : nums){
            if(set.contains(num)){
                count++;
            } else {
                set.add(num);
            }
        }
        return count;
    }
}
