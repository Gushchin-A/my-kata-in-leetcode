class Solution {
    public boolean canReach(int[] start, int[] target) {
        boolean startColor = start[0] % 2 == 0 && start[1] % 2 == 0 
        || start[0] % 2 != 0 && start[1] % 2 != 0;

        boolean targetColor = target[0] % 2 == 0 && target[1] % 2 == 0 
        || target[0] % 2 != 0 && target[1] % 2 != 0;

        return startColor == targetColor;
    }
}