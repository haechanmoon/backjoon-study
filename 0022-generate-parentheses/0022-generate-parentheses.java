class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();
        backtracking(result, new StringBuilder(), 0,0,n);
        return result;
    }

    private void backtracking(List<String> result, StringBuilder sb, int start, int end, int n){
        if(sb.toString().length()==n*2){
            result.add(sb.toString());
            return ;
        }

        if(start<n){
            sb.append("(");
            backtracking(result, sb, start+1, end, n);
            sb.deleteCharAt(sb.length()-1);
        }

        if(end < start) {
            sb.append(")");
            backtracking(result, sb, start, end+1, n);
            sb.deleteCharAt(sb.length()-1);
        }
    }
}