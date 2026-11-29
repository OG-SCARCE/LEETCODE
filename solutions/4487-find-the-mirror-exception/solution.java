class Solution {
    public int findMirrorException(int[] nums) {
        Set <Integer> set = new HashSet<>();

        for(int num : nums){
            set.add(num);
        }
        for(int num : set){
            int reversed = reverse(num);

            if(!set.contains(reversed)){
                return num;
            }
        }
        return -1;
    }
    private int reverse (int num){
        int reversed = 0;

        while(num > 0){
            reversed = reversed * 10 + num % 10;
            num /= 10;
        }
        return reversed;
    }
}
