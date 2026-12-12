class Solution {
    public String mostCommonWord(String paragraph, String[] banned) {
        paragraph = paragraph.toLowerCase();
        paragraph = paragraph.replaceAll("[^a-z]", " ");
        String[] arr = paragraph.trim().split("\\s+");

        Set<String> set = new HashSet<>();

        for (String ban : banned) {
            set.add(ban.toLowerCase());
        }

        Map<String, Integer> mp = new HashMap<>();

        int max = 0;
        String key = "";
        for (String i : arr) {
            if (!set.contains(i)) {
                mp.put(i, mp.getOrDefault(i, 0) + 1);
                if (mp.get(i) > max) {
                    max = mp.get(i);
                    key = i;
                }
            }
        }

        return key;

    }
}
