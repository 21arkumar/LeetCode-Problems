class Solution {
    public int sumCounts(List<Integer> nums) {
        int sumCount = 0;

        for(int i = 0; i < nums.size(); i++){
            Map<Integer, Integer> map = new HashMap<>();

            int j = i;

            while(j < nums.size()){
                int num = nums.get(j);
                if(!map.containsKey(num)){
                    map.put(num, 1);
                }
                sumCount += Math.pow(map.size(), 2);
                j++;
            }
        }
        return sumCount;
    }
}