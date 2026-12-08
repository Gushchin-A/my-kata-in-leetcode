class Solution {
    public int secondHighest(String s) {
        int max = -1;
        int second = -1;

        for (int i = 0; i < s.length(); i++) {
            char current = s.charAt(i);
            if (Character.isDigit(current)) {
                if (current - '0' > max) {
                    second = max;
                    max = current - '0';
                } else if (current - '0' > second && current - '0' != max) {
                    second = current - '0';
                }
            }
        }

        return second;
    }
}
