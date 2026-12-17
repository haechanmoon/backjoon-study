class Solution {
    /*
    가설을 세우고 피드백을 받는다.
    이거는 일단 왼쪽부터 해서 끝에서부터 훑는다. 만약 같은글자가 뒤에서 나온다면 안쪽도 left++ right--해서 계속 같은지 확인한다.
    만약 left<right 범위 안에서 모두 같다면 그것은 펠린드롬이고, max 에 글자수를 카운팅해준다.
    그거를 계속 옆으로 옮겨간다.첫번째 글자를 글자수만큼 지정해준다.
    만약 글자수가 max보다 크면 string과 글자수를 넣어준다.
    정답 string을 따로 마련해준다.
    그럼 시간복잡도는 O(N^2)이 될거고 공간복잡도는 O(1)이 될 것이다.

    힌트를 좀 받았다. 가운데부터 가는것이다. 근데 이거 흠...시간복잡도가 N^3이었다.
    아 근데 가운데서부터 가라는게 뭔소린지 잘 모르겠네..? 어떻게 하는거여?
    가운데서 부터 해도 결국 똑같이 N아닌가? 
    와 그니까 처음과 끝을 정하는게 아니라 이게 그니까 그거네.
    가운뎃값부터 채워보자! 
    이거 코드 읽고 한번 따라 쳐보자.!
    */
    private int start = 0;
    private int maxLen = 0;

    public String longestPalindrome(String s) {
        for(int i = 0 ;i<s.length();i++){
            expend(s,i,i);
            expend(s,i,i+1);
        }
        return s.substring(start, maxLen+start);
    }

    private void expend(String s, int left, int right){
        while(left>=0&&right<s.length()&&s.charAt(left)==s.charAt(right)){
            left--;
            right++;
        }
        if(right-left-1> maxLen){
            start = left+1;
            maxLen = right-left-1;
        }
    }
}