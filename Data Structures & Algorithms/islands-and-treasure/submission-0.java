class Solution {
    public void islandsAndTreasure(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] visit = new int[m][n];
        Queue<int[]> queue = new LinkedList<>();

        for(int r = 0; r < m; r ++) {
            for(int c = 0; c < n; c ++) {
                if(grid[r][c] == 0) {
                    queue.add(new int[]{r, c});
                    visit[r][c] = 1;
                }
            }
        }

        while(!queue.isEmpty()) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                int[] cell = queue.poll();
                int r = cell[0]; int c = cell[1];
                addroom(r+1, c, m, n, grid, visit, queue, grid[r][c] + 1);
                addroom(r-1, c, m, n, grid, visit, queue, grid[r][c] + 1);
                addroom(r, c+1, m, n, grid, visit, queue, grid[r][c] + 1);
                addroom(r, c-1, m, n, grid, visit, queue, grid[r][c] + 1);
            }
        }
    }

    private void addroom(int r, int c, int m, int n, int[][] grid, int[][] visit, Queue<int[]> queue, int dist){
        if(r < 0 || r >= m || c < 0 || c >= n || grid[r][c] == -1 || visit[r][c] == 1) {
            return;
        }
        grid[r][c] = dist;
        queue.add(new int[]{r, c});
        visit[r][c] = 1;
    }
}