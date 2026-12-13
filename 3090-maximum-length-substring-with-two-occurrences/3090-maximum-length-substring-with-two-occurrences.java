class Solution {
    public int maximumLengthSubstring(String s) {
        int[] freq = new int[26];
        int max = 0;
        
        int left = 0;
        int right = 0;
        while (right < s.length()) {
            char charCurrent = s.charAt(right);
            freq[charCurrent - 'a']++;

            if (freq[charCurrent - 'a'] > 2) {
                while (s.charAt(left) != charCurrent) {
                    freq[s.charAt(left) - 'a']--;
                    left++;
                }
                freq[s.charAt(left) - 'a']--;
                left++;
            }
            
            max = Math.max(max, right - left + 1);
            right++;
        }

        return max;
    }
}