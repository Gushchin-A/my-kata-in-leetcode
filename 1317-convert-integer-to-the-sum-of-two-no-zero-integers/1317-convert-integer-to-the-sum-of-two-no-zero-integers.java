class Solution {
    public int[] getNoZeroIntegers(int n) {
        int[] result = new int[2];
        int a = n - 1;
        int b = 1;

        while (isZeroInDigit(a) || isZeroInDigit(b)) {
            a--;
            b++;
        }

        result[0] = a;
        result[1] = b;

        return result;
    }

    private boolean isZeroInDigit(int n) {
        while (n > 0) {
            if (n % 10 == 0) {
                return true;
            }
            n /= 10;
        }

        return false;
    }
}