class Solution {
    public int minRange(int a, int b, int c) {
        int min = Math.min(a,Math.min(b, c));
        int max = Math.max(a,Math.max(b, c));
        int sum = a + b + c;

        if(max > sum - max){
            return (sum - max) - min;
        }
        return max - min;
    }
}
