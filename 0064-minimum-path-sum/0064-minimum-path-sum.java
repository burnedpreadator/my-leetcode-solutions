class Solution {
    private static final int[][] DIRS = {{0,1}, {1,0}};
    private Integer[][] dp;
    public int minPathSum(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        dp = new Integer[m][n];
        return shortestPath(0, 0, grid);
    }

    public int shortestPath(int r, int c, int[][] grid){
        int m = grid.length;
        int n = grid[0].length;

        if (r >= m || c >= n) {
            return Integer.MAX_VALUE;
        }
        if (r == m - 1 && c == n - 1) {
            return grid[r][c];
        }
        if(dp[r][c]!=null){
            return dp[r][c];
        }
        int bestNext = Integer.MAX_VALUE;
        for(int[] d : DIRS){
            bestNext = Math.min(bestNext, shortestPath(r+d[0], c+d[1], grid));
        }

        dp[r][c] = grid[r][c]+bestNext;
        return dp[r][c];
    }
}