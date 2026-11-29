class Solution {
    public int[] sortByBits(int[] arr) {
        int max = 0;
        for (int num : arr) {
            max = Math.max(max, Integer.bitCount(num));
        }
        
        List<List<Integer>> groupsBits = new ArrayList<>();
        
        for (int i = 0; i <= max; i++) {
            groupsBits.add(new ArrayList<>());
        }
        
        for (int num : arr) {
            int indexBits = Integer.bitCount(num);
            List<Integer> listBits = groupsBits.get(indexBits);
            listBits.add(num);
        }
        
        for (List<Integer> listBits : groupsBits) {
            Collections.sort(listBits);
        }
        
        int[] result = new int[arr.length];
        int indexRes = 0;
        for (List<Integer> listBits : groupsBits) {
            for (int num : listBits) {
                result[indexRes++] = num;
            }
        }
        
        return result;
    }
}