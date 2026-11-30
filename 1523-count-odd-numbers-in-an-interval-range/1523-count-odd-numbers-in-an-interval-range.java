class Solution {
    public int countOdds(int low, int high) {
        int range = high - low + 1;
        int result = range / 2;

        if (range % 2 == 0) {
            return result;
        } else {
            if (high % 2 != 0) {
                return result + 1;
            } else {
                return result;
            }
        }

    }
}