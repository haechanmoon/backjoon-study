class Solution {

    private Queue<int[]> que;
    private boolean[][] visited;
    private final int[] dx = {0,1,0,-1};
    private final int[] dy = {1,0,-1,0};
    private char[][] grid;

    public int numIslands(char[][] grid) {
        this.grid = grid;
        int m = grid.length;
        int n = grid[0].length;
        int count = 0;

        que = new LinkedList<>();
        visited = new boolean[m][n];
        for(int i = 0; i<m;i++){
            for(int j = 0 ;j<n;j++){
                if (grid[i][j] == '1' && !visited[i][j]) {
                    count++;
                    bfs(i,j);
                }
            }
        }
        return count;
    }

    private void bfs(int row, int column){
        visited[row][column] = true;
        que.offer(new int[]{row, column});

        while(!que.isEmpty()){
            int[] current = que.poll();

            int r = current[0];
            int c = current[1];

            for(int i = 0 ;i<4;i++){
                int nr = r+dx[i];
                int nc = c+dy[i];
                
                if(nr>=0&&nr<grid.length&&nc>=0&&nc<grid[0].length
                && grid[nr][nc] == '1' && !visited[nr][nc]){
                    visited[nr][nc] = true;
                    que.offer(new int[]{nr,nc});
                }
            }
        }
    }
}