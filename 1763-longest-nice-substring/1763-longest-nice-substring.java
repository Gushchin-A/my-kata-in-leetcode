class Solution {
    public String longestNiceSubstring(String s) {
        int max = 0;
        int[] indices = new int[2]; 

        for (int i = 0; i < s.length(); i++) {

            boolean[] lower = new boolean[26];
            boolean[] upper = new boolean[26];

            if (Character.isLowerCase(s.charAt(i))) {
                lower[s.charAt(i) - 'a'] = true;
            } else {
                upper[s.charAt(i) - 'A'] = true;
            }

            for (int j = i + 1; j < s.length(); j++) {
                if (Character.isLowerCase(s.charAt(j))) {
                    lower[s.charAt(j) - 'a'] = true;
                } else {
                    upper[s.charAt(j) - 'A'] = true;
                }

                boolean isNice = true;
                for (int k = 0; k < 26; k++) {
                    if (lower[k] != upper[k]) {
                        isNice = false;
                        break;
                    }
                }

                if (isNice) {
                    if (j - i + 1 > max) {
                        indices[0] = i;
                        indices[1] = j;
                        max = j - i + 1;
                    }
                }
            }
        }

        if (max == 0) {
            return "";
        }

        return s.substring(indices[0], indices[1] + 1);
    }
}