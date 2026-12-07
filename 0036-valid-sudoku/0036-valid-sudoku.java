class Solution {
    public boolean isValidSudoku(char[][] board) {
        boolean row = validateRow(board);
        boolean column = validateColumn(board);
        boolean box = validateBox(board);

        return row && column && box;
    }

    private boolean validateRow(char[][] board){ //여기는 가로들을 검증
        for(int i = 0;i<9;i++){
            Set<Character> set = new HashSet<>();
            for(int j = 0 ;j<9;j++){
                if(board[i][j]=='.'){
                    continue;
                }
                if(set.contains(board[i][j])){
                    return false;
                }
                set.add(board[i][j]);
            }
        }
        return true;
    }

    private boolean validateColumn(char[][] board){//여기는 세로들을 검증
        for(int i = 0;i<9;i++){
            Set<Character> set = new HashSet<>();
            for(int j = 0 ;j<9;j++){
                if(board[j][i]=='.'){
                    continue;
                }
                if(set.contains(board[j][i])){
                    return false;
                }
                set.add(board[j][i]);
            }
        }
        return true;
    }

    private boolean validateBox(char[][] board){//여기는 박스들을 검증
        for(int i = 0;i<3;i++){
            for(int j = 0;j<3;j++){
                Set<Character> set = new HashSet<>();
                for(int k = i*3;k<i*3+3;k++){
                    for(int l = j*3;l<j*3+3;l++){
                        if(board[k][l]=='.'){
                            continue;
                        }
                        if(set.contains(board[k][l])){
                            return false;
                        }
                        set.add(board[k][l]);
                    }
                }
            }
        }
        return true;
    }
}