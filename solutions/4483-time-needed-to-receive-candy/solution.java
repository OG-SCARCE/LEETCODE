class Solution {
    public int candyDistribution(int numAdults, int numChildren) {
        long bobPosition = numChildren + 1L;

        long fullRounds = numAdults / 4;
        long remainingAdults = numAdults % 4;

        long rounds;

        if(bobPosition <= 8 * fullRounds){
            rounds = (bobPosition + 7) / 8 - 1;
        }
        else {
            long remainingChildren = bobPosition - 8 * fullRounds;
            long firstBatch = 12 - remainingAdults;

            rounds = fullRounds;

            if(remainingChildren > firstBatch){
                rounds += (remainingChildren - firstBatch + 11) / 12;
            }
        }
        return (int) (rounds * 5);
    }
}
