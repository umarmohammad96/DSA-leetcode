class Solution {
    public int minPathSum(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int dp[][] = new int[m][n];
        for(int[] row :dp){
            Arrays.fill(row,-1);
        }
        return solve(m-1, n-1, grid, dp);
    }
    public int solve(int i, int j , int[][] grid, int[][] dp){
        if(i < 0 || j < 0 || i >= grid.length || j>=grid[0].length){
            return (int)1e8;
        }

        if(i == 0 && j == 0){
            return grid[0][0];
        }
        if(dp[i][j] != -1){
            return dp[i][j];
        }
        int up = grid[i][j] + solve(i-1, j , grid, dp);
        int left = grid[i][j] + solve(i, j-1, grid, dp);
        return dp[i][j]=Math.min(up, left);
    }
}