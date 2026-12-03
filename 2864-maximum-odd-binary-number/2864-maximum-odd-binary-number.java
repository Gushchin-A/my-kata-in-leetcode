class Solution {
    public String maximumOddBinaryNumber(String s) {
        int[] bits = new int[2];
        for (char ch : s.toCharArray()) {
            if (ch == '0') {
                bits[0]++;
            } else {
                bits[1]++;
            }
        }

        StringBuilder result = new StringBuilder();

        int one = bits[1];
        for (int i = 0; i < one; i++) {
            if (bits[1] == 1) {
                break;
            }
            result.append('1');
            bits[1]--;
        }

        int zero = bits[0];
        for (int i = 0; i < zero; i++) {
            result.append('0');
            bits[0]--;
        }

        result.append('1');

        return result.toString();
    }
}
