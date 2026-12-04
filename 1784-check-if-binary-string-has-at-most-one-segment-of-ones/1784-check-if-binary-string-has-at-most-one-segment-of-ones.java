class Solution {
    public boolean checkOnesSegment(String s) {
        boolean hasZero = false;
        
        for (char ch : s.toCharArray()) {
            if (ch == '0') {
                hasZero = true;
            }
            if (hasZero && ch == '1') {
                return false;
            }
        }
        
        return true;
    }
}
