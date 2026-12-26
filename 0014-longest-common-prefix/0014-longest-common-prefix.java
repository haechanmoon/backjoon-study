class Solution {
    public String longestCommonPrefix(String[] strs) {
        if(strs.length==0){
            return "";
        }
        char[] arr = strs[0].toCharArray();
        StringBuilder sb = new StringBuilder();
        int index =0;
        while(index<arr.length){
            for(String s : strs){
                if(index >= s.length() || s.charAt(index)!=arr[index]){
                    return sb.toString();
                }
            }
            sb.append(arr[index]);
            index++;
        }
        return sb.toString();
    }
}