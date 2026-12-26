class Solution {
    public String mergeAlternately(String word1, String word2) {
        StringBuilder word = new StringBuilder();
        int p1 = 0;
        int p2 = 0;
        int l1 = word1.length();
        int l2 = word2.length();

        while (p1 < l1 || p2 < l2) {
            if (p1 < l1) {
                word.append(word1.charAt(p1));
                p1++;
            }
            if (p2 < l2) {
                word.append(word2.charAt(p2));
                p2++;
            }
        }

        return word.toString();
    }
}