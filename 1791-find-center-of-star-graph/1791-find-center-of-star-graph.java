class Solution {
    public int findCenter(int[][] edges) {
        int candidate1 = edges[0][0];
        int candidate2 = edges[0][1];

        if (candidate1 == edges[1][0] || candidate1 == edges[1][1]) {
            return candidate1;
        } else { 
            return candidate2;
        }
    }
}
