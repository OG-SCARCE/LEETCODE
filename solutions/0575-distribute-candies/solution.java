class Solution {
    public int distributeCandies(int[] candyType) {
        Arrays.sort(candyType);

        int count = 1;
        int limit = candyType.length / 2;

        for (int i = 1; i < candyType.length; i++) {
            if (candyType[i] != candyType[i - 1]) {
                count++;
            }

            if (count == limit) {
                break;
            }
        }

        return Math.min(count, limit);
    }
}
