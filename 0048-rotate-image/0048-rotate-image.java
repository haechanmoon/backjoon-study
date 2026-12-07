class Solution {
    public void rotate(int[][] matrix) {
        int N = matrix.length;
        int[][] result = new int[N][N];
        for(int i = 0 ;i<N;i++){
            for(int j = 0;j<N;j++){
                int a = j;
                int b = N-i-1;
                result[a][b] = matrix[i][j];
            }
        }
        for(int i = 0 ;i<N;i++){
            for(int j = 0 ;j<N;j++){
                matrix[i][j] = result[i][j];
            }
        }
    }
}