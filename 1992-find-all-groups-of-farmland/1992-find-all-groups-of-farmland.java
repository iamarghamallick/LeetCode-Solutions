class Solution {
    public int[][] findFarmland(int[][] land) {
        int n = land.length;
        int m = land[0].length;

        boolean[][] visited = new boolean[n][m];
        ArrayList<int[]> ans = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (land[i][j] == 1 && !visited[i][j]) {
                    int[] res = new int[] { i, j, i, j };
                    dfs(i, j, land, visited, res);
                    ans.add(res);
                }
            }
        }

        return ans.toArray(new int[0][]);
    }

    private void dfs(int i, int j, int[][] land, boolean[][] visited, int[] res) {
        int n = land.length;
        int m = land[0].length;

        if (i >= n || j >= m) {
            return;
        }

        int[][] dirs = new int[][] {
                { 0, 1 }, { 0, -1 }, { -1, 0 }, { 1, 0 }
        };

        visited[i][j] = true;

        res[0] = Math.min(res[0], i);
        res[1] = Math.min(res[1], j);
        res[2] = Math.max(res[2], i);
        res[3] = Math.max(res[3], j);

        for (int[] dir : dirs) {
            int ni = i + dir[0];
            int nj = j + dir[1];

            if (0 <= ni && ni < n && 0 <= nj && nj < m &&
                    land[ni][nj] == 1 &&
                    !visited[ni][nj]) {
                dfs(ni, nj, land, visited, res);
            }
        }
    }
}
