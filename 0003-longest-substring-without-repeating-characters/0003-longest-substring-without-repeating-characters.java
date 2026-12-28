class Solution {
    public int lengthOfLongestSubstring(String s) {
        int max = 0;
        for(int i = 0 ;i<s.length();i++){
            Set<Character> set = new HashSet<>();
            int size = 0;
            for(int j = i;j<s.length();j++){
                if(set.contains(s.charAt(j))){
                    break;
                }
                set.add(s.charAt(j));
                size++;
            }
            max = Math.max(size, max);
        }
        return max;
    }
}