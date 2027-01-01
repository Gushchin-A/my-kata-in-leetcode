class Solution {
    public int subsetXORSum(int[] nums) {
        return getSumXor(nums, 0, 0);
    }

    private int getSumXor(int[] nums, int index, int currentXor) {
        if (index == nums.length) {
            return currentXor;
        }

        return getSumXor(nums, index + 1, currentXor ^ nums[index]) + getSumXor(nums, index + 1, currentXor);
    }
}
