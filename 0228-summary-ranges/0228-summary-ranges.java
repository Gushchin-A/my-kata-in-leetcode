class Solution {
    public List<String> summaryRanges(int[] nums) {
        List<String> result = new ArrayList<>();

        if (nums.length == 0) {
            return result;
        }

        int range = 0;
        String start = String.valueOf(nums[0]);
        for (int i = 0; i < nums.length; i++) {
            if (i + 1 < nums.length) {
                long current = (long) nums[i];
                long next = (long) nums[i + 1];
                if (next == current + 1) {
                    range++;
                } else {
                    if (range != 0) {
                        result.add(start + "->" + String.valueOf(nums[i]));
                        start = String.valueOf(nums[i + 1]);
                        range = 0;
                    } else {
                        result.add(start);
                        start = String.valueOf(nums[i + 1]);
                    }
                }
            } else {
                if (range != 0) {
                    result.add(start + "->" + String.valueOf(nums[i]));
                    range = 0;
                } else {
                    result.add(start);
                }
            }
        }

        return result;
    }
}