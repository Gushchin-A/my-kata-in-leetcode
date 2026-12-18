class Solution {
    public int[] numberOfPairs(int[] nums) {
        int[] freq = new int[101];
        for (int num : nums) {
            freq[num]++;
        }

        int answer[] = new int[2];
        for (int f : freq) {
            if (f % 2 == 0) {
                answer[0] += f / 2;
            } else {
                answer[0] += f / 2;
                answer[1] += 1;
            }
        }

        return answer;
    }
}