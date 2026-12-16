class Solution {
    public void setZeroes(int[][] matrix) {

        Set<Integer> colums = new HashSet<>();
        Set<Integer> rows =new HashSet<>();
        for(int i = 0; i<matrix.length;i++){
            for(int j = 0; j<matrix[0].length;j++){
                if(matrix[i][j]==0){
                    colums.add(j);
                    rows.add(i);
                }
            }
        }

        for(int i =0 ;i<matrix.length;i++){
            for(int j =0;j <matrix[0].length;j++){
                if(colums.contains(j)){
                    matrix[i][j] = 0;
                }
                if(rows.contains(i)){
                    matrix[i][j] = 0;
                }
            }
        }
    }
}