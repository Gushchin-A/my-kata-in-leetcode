class Solution {
    public List<Integer> findValidElements(int[] nums) {
        int n = nums.length;
        List<Integer> result = new ArrayList<>();
        result.add(nums[0]);

        if (n == 1) {
            return result;
        }

        for (int i = 1; i < n - 1; i++) {
            boolean isValid = true;

            for (int r = i + 1; r < n; r++) {
                if (nums[i] <= nums[r]) {
                    isValid = false;
                    break;
                }
            }

            if (isValid) {
                result.add(nums[i]);
                continue;
            }

            isValid = true;

            for (int l = i - 1; l >= 0; l--) {
                if (nums[i] <= nums[l]) {
                    isValid = false;
                    break;
                }
            }

            if (isValid) {
                result.add(nums[i]);
            }
        }

        result.add(nums[n - 1]);

        return result;
    }
}
