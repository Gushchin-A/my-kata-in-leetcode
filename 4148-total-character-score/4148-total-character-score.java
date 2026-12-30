class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int[] freq = new int[26];
        for (int i = 0; i < word.length(); i++) {
            freq[word.charAt(i) - 'a']++;
        }

        int result = 0;
        for (int i = 0; i < chars.length(); i++) {
            if (freq[chars.charAt(i) - 'a'] > 0) {
                result += Math.min(freq[chars.charAt(i) - 'a'], limits[i]);
            }
        }

        return result;
    }
}
