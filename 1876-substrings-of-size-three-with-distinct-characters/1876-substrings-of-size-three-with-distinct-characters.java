class Solution {
    public int countGoodSubstrings(String s) {
        if (s.length() < 3) {
            return 0;
        }
        
        int[] freq = new int[26];

        for (int i = 0; i < 3; i++) {
            freq[s.charAt(i) - 'a']++;
        }

        int result = 0;

        if (isGoodSubstring(freq)) {
            result++;
        }

        int left = 0;
        int right = 3;
        while (right < s.length()) {
            freq[s.charAt(right) - 'a']++;
            freq[s.charAt(left) - 'a']--;

            if (isGoodSubstring(freq)) {
                result++;
            }

            right++;
            left++;
        }

        return result;
    }

    private boolean isGoodSubstring(int[] freq) {
        for (int f : freq) {
            if (f > 1) {
                return false;
            }
        }

        return true;
    }
}
