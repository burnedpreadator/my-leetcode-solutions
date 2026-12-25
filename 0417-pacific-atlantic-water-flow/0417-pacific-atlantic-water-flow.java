class Solution {
    public List<List<Integer>> list = new ArrayList<>();
    private static final int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        int rows = heights.length;
        int cols = heights[0].length;
        System.out.println("r-> " + rows+ " c-> "+ cols);
        boolean[][] pacific = new boolean[rows][cols];
        boolean[][] atlantic = new boolean[rows][cols];

        for (int c=0; c<cols; c++){
            dfs(heights, pacific, 0, c, heights[0][c]);
            dfs(heights, atlantic, rows-1, c, heights[rows-1][c]);
        }

        for(int r=0; r<rows; r++){
            dfs(heights, pacific, r, 0, heights[r][0]);
            dfs(heights, atlantic, r, cols-1, heights[r][cols-1]);
        }

        for(int r=0; r<rows;r++){
            for(int c=0; c<cols; c++){
                if(pacific[r][c] && atlantic[r][c]){
                    list.add(List.of(r, c));
                }
            }
        }

        return list;
    }

    public void dfs(int[][] heights, boolean[][] reachable, int r, int c, int prevHeight){
        if(r<0 || r>=heights.length || c<0 || c>=heights[0].length){
            return;
        }

        if(reachable[r][c] || heights[r][c] < prevHeight){
            return;
        }
        reachable[r][c] = true;

        for(int[] d:dirs){
            dfs(heights, reachable, r+d[0], c+d[1], heights[r][c]);
        }
    }
}