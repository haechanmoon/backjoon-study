class Solution {


    /*
    의사코드를 한번 짜보겠습니다.
    필요한 것을 써보겠습니다.
    변수 : 인덱스
    dfs
    상하좌우
    boolean result;뭐 이정도면 될 것 같은데?
    
    그니까 일단 0,0부터 끝까지 돈다고 생각해야해. 일단 만난게 word.charAt(index)랑 같아? 그러면
    dfs를 돌리는거야. 자. 일단. index++ 해주고 상하좌우로 돌려. 그게 만약에 index가 또 있다? 그럼 또 dfs()돌려. 
    그거 반복하는거야. 그래서 이게 확인을 할 수 있게 되겠지. 그거를 코드로 좀 짜면 될 것 같은데?근데 isVisited는 무조건 있어야 하긴 하곘다. 
    근데 나올때는 깨끗하게 유지해줘야해. index--도 해줘야하고, visited도 돌려놔야함.
    */

    public boolean[][] isVisited;
    public int index = 0;
    public final int[] dc = {0,1,0,-1};
    public final int[] dr = {1,0,-1,0};
    public char[][] board;
    public String word;

    public boolean exist(char[][] board, String word) {
        this.board = board;
        this.word = word;
        isVisited = new boolean[board.length][board[0].length];
        for(int r=0;r<board.length;r++){
            for(int c=0;c<board[0].length;c++){
                if(dfs(r,c,0)){
                    return true;
                }
            }
        }
        return false;
    }

    private boolean dfs(int r, int c, int index){
        if(index == word.length()){
            return true;
        }
        if(r<0 || r>= board.length || c<0 || c>= board[0].length){
            return false;
        }
        if(isVisited[r][c]){
            return false;
        }
        if(board[r][c] != word.charAt(index)){
            return false;
        }

        isVisited[r][c] = true;

        boolean found = false;
        for(int d = 0 ; d<4;d++){
            int nextR = r+dr[d];
            int nextC = c+dc[d];
            if(dfs(nextR, nextC, index+1)){
                found = true;
                break;
            }
        }

        isVisited[r][c] = false;
        return found;
    }
}