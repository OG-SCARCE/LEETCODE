class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int[] freq = new int[26];

        for(char c : word.toCharArray()){
            freq[c - 'a']++;
        }

        int score = 0;

        for(int i = 0; i < chars.length(); i++){
            int count = freq[chars.charAt(i) - 'a'];
            score += Math.min(count, limits[i]);
        }
        return score;
    }
}
