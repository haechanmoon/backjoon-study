class Solution {
    /*
    for(int i = 0;i<s.length();i++)
    첫번째 부터 substirng계속 늘려가면서 중복있나 확인 후 count늘려가기. 근데 이거 뭔 기발한 아이디어가 있나?흠. 뭐 있을까? 
    그렇게 해서 일단 풀면 될 것 같긴한데?
    근데 중복검사 함수를 따로 만들면 편하긴 할듯. ㅋㅋ 
    아 근데 N^2는 일단 하면 안되긴해서... 내방식은 좀 버려야 될 것 같긴한데 말이야.


    */


    public int lengthOfLongestSubstring(String s) {
        Set<Character> chars = new HashSet<>();
        int left = 0;
        int max = 0;
        for(int right =0; right<s.length();right++){
            char c = s.charAt(right);
            while(chars.contains(c)){
                chars.remove(s.charAt(left));
                left++;
            }
            chars.add(c);
            max = Math.max(max, right-left+1);
        }
        return max;
    }
}