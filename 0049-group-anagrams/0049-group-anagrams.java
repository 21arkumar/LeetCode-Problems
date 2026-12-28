class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        int n = strs.length;
        List<List<String>> res = new ArrayList<>();

        Map<String, List<String>> map = new HashMap<>();

        for(int i = 0; i < n; i++){
            char[] ch = strs[i].toCharArray();
            Arrays.sort(ch);
            String word = new String(ch);

            if(!map.containsKey(word)){
                List<String> list = new ArrayList<>();
                list.add(strs[i]);
                map.put(word, list);
            }else{
                map.get(word).add(strs[i]);
            }
        }

        map.forEach((key, value) -> {
            res.add(value);
        });

        Collections.sort(res, Comparator.comparingInt(List::size));

        return res;
    }
}