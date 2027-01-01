class Solution {
    public String longestCommonPrefix(String[] strs) {
        StringBuilder prefix = new StringBuilder(strs[0]);

        for(int i = 1; i < strs.length; i++){
            int len = prefix.length() < strs[i].length() ? prefix.length() : strs[i].length();
            int j = 0;

            while(j < len){
                if(prefix.charAt(j) != strs[i].charAt(j)){
                    break;
                }
                j++;
            }

            prefix.setLength(j);

            if(prefix.isEmpty()){
                break;
            }
        }

        return prefix.toString();
    }
}