class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int m = 0;
        int n = matrix[0].length -1;

        while(m<matrix.length&&n>=0){
            int cur = matrix[m][n];
            if(cur==target){
                return true;
            }
            if(cur>target){
                n--;
            } else{
                m++;
            }
        }
        return false;
    }
}