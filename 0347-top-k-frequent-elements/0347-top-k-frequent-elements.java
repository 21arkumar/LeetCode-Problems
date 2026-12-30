class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        List<int[]> arr = new ArrayList<>();

        Map<Integer, Integer> freq = new HashMap<>();

        for(int n : nums){
            freq.put(n, freq.getOrDefault(n, 0)+1);
        }
                    System.out.println(freq.size());

        for(Map.Entry<Integer, Integer> e : freq.entrySet()){
            arr.add(new int[]{e.getValue(), e.getKey()});
        }

        arr.sort((a,b) -> b[0]-a[0]);
        
        int[] res = new int[k];
        for (int i = 0; i < k; i++) {
            res[i] = arr.get(i)[1];
        }

        return res;
    }
}