//일단 정제를 좀 해줘야함. 
class Solution {
    public boolean isPalindrome(String s) {
        char[] arr = s.toCharArray();
        StringBuilder sb = new StringBuilder();
        for(char c : arr){
            if(Character.isLetterOrDigit(c)){
                sb.append(Character.toLowerCase(c));
            }
        }
        String refined = sb.toString();
        int left = 0;
        int right = refined.length()-1;
        while(left<right){
            if(refined.charAt(left)==refined.charAt(right)){
                left++;
                right--;
            } else{
                return false;
            }
        }
        return true;
    }
}