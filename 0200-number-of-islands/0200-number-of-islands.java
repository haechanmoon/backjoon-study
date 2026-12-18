/*
와 이거 풀었었는데 ㄷㄷㄷ
이거 그 거잖아. 그루핑 해가지고 
이거 근데 지금 딱 보니까 BFS임 ㅇㅇ.
*/

class Solution {

    public boolean[][] visited;
    public final int[] dr = {-1, 1, 0, 0};   // 위, 아래, 왼쪽, 오른쪽 (행 변화)
    public final int[] dc = {0, 0, -1, 1};   // (열 변화)
    public Queue<int[]> que;
    public char[][] grid;
    public int rows;
    public int cols;

    public int numIslands(char[][] grid) {
        this.grid = grid;
        rows = grid.length;
        cols = grid[0].length;
        visited = new boolean[rows][cols];
        que = new LinkedList<>();

        int count = 0;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == '1' && !visited[r][c]) {
                    count++;        // 새 섬 발견
                    bfs(r, c);      // 이 섬을 통째로 방문 처리
                }
            }
        }

        return count;
    }

    private void bfs(int startR, int startC) {
        visited[startR][startC] = true;
        que.offer(new int[]{startR, startC});

        while (!que.isEmpty()) {
            int[] current = que.poll();
            int r = current[0];
            int c = current[1];

            for (int d = 0; d < 4; d++) {
                int nextR = r + dr[d];
                int nextC = c + dc[d];

                if (nextR < 0 || nextR >= rows || nextC < 0 || nextC >= cols) {
                    continue;   // 범위 밖
                }
                if (grid[nextR][nextC] == '0') {
                    continue;   // 물
                }
                if (visited[nextR][nextC]) {
                    continue;   // 이미 방문
                }

                visited[nextR][nextC] = true;   // 넣을 때 방문 표시
                que.offer(new int[]{nextR, nextC});
            }
        }
    }
}