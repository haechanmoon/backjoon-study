
//의사코드 한번 적어보자. 
/*
스트링들을 정렬함.
숫자를받아야함.
문자들을 정렬해. 
숫자들을 받았으면 있잖아. 숫자를 어떻게 할 것인가?

*/




class Solution {

    public List<String> result = new ArrayList<>();
    public final String[] letters = {"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};

    public List<String> letterCombinations(String digits) {
       if(digits.length()==0){
        return result;
       }

       dfs(digits, 0,"");
       return result;
    }

    private void dfs(String digits, int index, String current){

        if(index==digits.length()){
            result.add(current);
            return ;
        }


       int digit = digits.charAt(index)-'0';
       String s = letters[digit];

       for(int i= 0; i<s.length();i++){ 
            char c = s.charAt(i);
            dfs(digits, index+1, current + c);
       }
    }
}