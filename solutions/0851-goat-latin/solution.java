class Solution {
    public String toGoatLatin(String sentence) {
        String[] arr = sentence.split(" ");
        StringBuilder sb = new StringBuilder();
        int count = 1;
        for (String s : arr) {
            if ("aeiouAEIOU".indexOf(s.charAt(0)) == -1) {
                sb.append(s.substring(1));
                sb.append(s.charAt(0));
            } else
                sb.append(s);
            sb.append("ma");
            sb.append("a".repeat(count));
            sb.append(" ");
            count++;
        }
        sb.deleteCharAt(sb.length() - 1);
        return sb.toString();
    }
}
