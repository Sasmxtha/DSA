class Solution {

    public int find(char[][] grid, Boolean[][] map, int i, int j, int l, int h) {

        if (i < 0 || i >= l || j < 0 || j >= h)
            return 0;

        if (map[i][j] == true)
            return 0;

        if (grid[i][j] == '0')
            return 0;

        map[i][j] = true;

        find(grid, map, i - 1, j, l, h);
        find(grid, map, i + 1, j, l, h);
        find(grid, map, i, j - 1, l, h);
        find(grid, map, i, j + 1, l, h);

        return 1;
    }

    public int numIslands(char[][] grid) {

        int l = grid.length;
        int h = grid[0].length;

        Boolean[][] map = new Boolean[l][h];

        for (int i = 0; i < l; i++) {
            for (int j = 0; j < h; j++) {
                map[i][j] = false;
            }
        }

        int count = 0;

        for (int i = 0; i < l; i++) {
            for (int j = 0; j < h; j++) {

                if (grid[i][j] == '1' && map[i][j] == false) {
                    count += find(grid, map, i, j, l, h);
                }
            }
        }

        return count;
    }
}