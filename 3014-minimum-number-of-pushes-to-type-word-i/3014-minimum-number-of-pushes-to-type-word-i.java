class Solution {
    public int minimumPushes(String word) {
        int keypadsCircle1 = 8;
        int keypadsCircle2 = 24;
        int keypadsCircle3 = 48;
        int n = word.length();

        if (n < 9) {
            return n;
        } else if (n > 8 && n < 17) {
            return keypadsCircle1 + ((n - keypadsCircle1) * 2); 
        } else if (n > 16 && n < 25) {
            return keypadsCircle2 + ((n - keypadsCircle1 * 2) * 3);
        } else {
            return keypadsCircle3 + ((n - keypadsCircle1 * 3) * 4);
        }
    }
}