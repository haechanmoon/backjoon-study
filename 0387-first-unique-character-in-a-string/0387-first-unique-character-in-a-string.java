class Solution {
    public int firstUniqChar(String s) {
        int[] eng = new int[26];
        for(char c : s.toCharArray()){
            eng[c-'a']++;
        }
        for(int i =0;i<s.length();i++){
            if(eng[s.charAt(i)-'a']==1){
                return i;
            }  
        }
        return -1;
    }
}