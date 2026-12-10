class Solution {
    public List<List<Integer>> mergeSimilarItems(int[][] items1, int[][] items2) {
        int[] uniqWeight = new int[1001];

        for (int i = 0; i < items1.length; i++) {
            uniqWeight[items1[i][0]] += items1[i][1];
        }

        for (int i = 0; i < items2.length; i++) {
            uniqWeight[items2[i][0]] += items2[i][1];
        }

        List<List<Integer>> result = new ArrayList<>();
        for (int i = 0; i < uniqWeight.length; i++) {
            if (uniqWeight[i] != 0) {
                result.add(List.of(i, uniqWeight[i]));
            }
        }

        return result;
    }
}
