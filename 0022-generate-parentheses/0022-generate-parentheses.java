//스택을 쓰는건 무조건 맞는거같음. 
//일단 받은 숫자만큼의 쌍을 준비해야하는 것은 맞음. 
//n/2만큼의 여괄을 만들어놓고 숫자를 정하는거지. 언제나올지. 
// n<=8
// 절대 )가 먼저 올 수 없다! 이것만 지키면 모든 경우의 수는 다 가능함!
// 그래서 일단 dfs를 쓰는게 맞는것같음.
// 쭉 들어갔다가 나오는 방향으로 하면 될 것 같은데?
/*
스택을 만든다. ((())) 이거를 어떻게 순서를 잘 짜서 넣는다. 어디에 넣을지만 정하면 된다. 단. 마지막에만 아니면! 그리고 빈 스택인데 )만 아니면 상관이 없는데 
내가 그걸 직접 만들어야하니까 그게 좀 힘든 것 같다. !
*/


class Solution {

    public List<String> result = new ArrayList<>();

    public List<String> generateParenthesis(int n) {
        if(n==0){
            return result;
        }

        dfs(n, 0,0,"");
        return result;
    }

    private void dfs(int n, int open, int close, String current) {

    // 1. 끝났으면 (current 길이가 2*n): result에 넣고 return
        if(current.length()==2*n){
            result.add(current);
            return;
        }

    // 2. open < n 이면: "(" 를 붙여서 재귀 (open + 1)
        if(open<n){
            dfs(n, open+1, close, current+"(");
        }

    // 3. close < open 이면: ")" 를 붙여서 재귀 (close + 1)
        if(close<open){
            dfs(n,open, close+1, current+")");
        }
    }
}