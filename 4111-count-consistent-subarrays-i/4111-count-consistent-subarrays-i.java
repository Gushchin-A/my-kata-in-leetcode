class Solution {
    public int countConsistent(int[] nums) {
        int result = 0;

        for (int i = 0; i < nums.length; i++) {
            int bitwise = nums[i];
            for (int j = i; j < nums.length; j++) {
                bitwise = bitwise & nums[j];
                if (isConsistentSubarrays(nums, i, j, bitwise)) {
                    result++;
                }
            }
        }

        return result;
    }

    private boolean isConsistentSubarrays(int[] nums, int start, int end, int bitwise) {
        int min = Integer.MAX_VALUE;
        for (int i = start; i <= end; i++) {
            min = Math.min(min, nums[i]);
        }

        return bitwise == min;
    }
}
