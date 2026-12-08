class Solution {
    public String longestCommonPrefix(String[] strs) {
        //prefix means the flow comes from the first
        String s = strs[0];
        int n = s.length();
        int count = 0;
        for(int i = 0 ;i<n;i++){
            for(String str : strs){
                if(str.length()<=i||str.charAt(i)!=s.charAt(i)){
                    return s.substring(0,i);
                }
            }
        }
        return s;
    }
}
