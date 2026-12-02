class Solution {
    public int sumIndicesWithKSetBits(List<Integer> nums, int k) {
        int result = 0;

        for (int i = 0; i < nums.size(); i++) {
            if (isKSetBits(i, k)) {
                result += nums.get(i);
            }
        }

        return result;
    }

    private boolean isKSetBits(int n, int k) {
        String binary = Integer.toBinaryString(n);
        for (char ch : binary.toCharArray()) {
            if (ch == '1') {
                k--;
            }
        }

        return k == 0;
    }
}