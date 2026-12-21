class Solution {
    public int passThePillow(int n, int time) {
        int i = 0;
        int result = 1;

        while (i < time) {
            for (int j = 1; j < n; j++) {
                result++;
                i++;
                if (i == time) {
                    break;
                }
            }

            if (i == time) {
                    break;
                }

            for (int j = n; j > 1; j--) {
                result--;
                i++;
                if (i == time) {
                    break;
                }
            }
        }

        return result;
    }
}