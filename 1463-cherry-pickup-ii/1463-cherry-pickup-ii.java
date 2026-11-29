class Solution {
    public int rec1(int[][] matrix, int r, int c1, int c2, int[][][] dp) {
        int n = matrix.length;
        int m = matrix[0].length;

        if (c1 < 0 || c2 < 0 || c1 >= m || c2 >= m) {
            return Integer.MIN_VALUE;
        }

        if (r == n - 1) {
            if (c1 == c2) {
                return matrix[r][c1];
            }
            return matrix[r][c1] + matrix[r][c2];
        }

        if (dp[r][c1][c2] != -1) {
            return dp[r][c1][c2];
        }

        int a = rec1(matrix, r + 1, c1 - 1, c2 - 1, dp);
        int b = rec1(matrix, r + 1, c1 - 1, c2, dp);
        int c = rec1(matrix, r + 1, c1 - 1, c2 + 1, dp);
        int d = rec1(matrix, r + 1, c1, c2 - 1, dp);
        int e = rec1(matrix, r + 1, c1, c2, dp);
        int f = rec1(matrix, r + 1, c1, c2 + 1, dp);
        int g = rec1(matrix, r + 1, c1 + 1, c2 - 1, dp);
        int h = rec1(matrix, r + 1, c1 + 1, c2, dp);
        int i = rec1(matrix, r + 1, c1 + 1, c2 + 1, dp);

        int sum = matrix[r][c1];
        if (c1 != c2) sum += matrix[r][c2];

        dp[r][c1][c2] = sum + Math.max(Math.max(Math.max(a,b), Math.max(c,d)),
                         Math.max(Math.max(e,f), Math.max(g, Math.max(h,i))));

        return dp[r][c1][c2];
    }

    // public int rec2(int[][] matrix, int r, int c1, int c2, int[][][] dp) {
    //     return rec1(matrix, r, c1, c2, dp);
    // }

    public int cherryPickup(int[][] matrix) {
        int n = matrix.length;
        int m = matrix[0].length;

        int[][][] dp = new int[n][m][m];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                Arrays.fill(dp[i][j], -1);
            }
        }

        return rec1(matrix, 0, 0, m - 1, dp);
    }
}