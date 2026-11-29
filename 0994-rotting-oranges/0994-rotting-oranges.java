import java.util.*;

class Solution {

    public int orangesRotting(int[][] grid) {

        Queue<int[]> q = new LinkedList<>();

        int fresh = 0;
        int count = 0;

        int row = grid.length;
        int col = grid[0].length;

        for(int i = 0; i < row; i++){
            for(int j = 0; j < col; j++){

                if(grid[i][j] == 2){
                    q.offer(new int[]{i, j});
                }

                if(grid[i][j] == 1){
                    fresh++;
                }
            }
        }

        int[][] dir = {
            {0,-1},
            {0,1},
            {-1,0},
            {1,0}
        };

        while(!q.isEmpty() && fresh > 0){

            int s = q.size();

            for(int i = 0; i < s; i++){

                int[] x = q.poll();

                int r = x[0];
                int c = x[1];

                for(int j = 0; j < 4; j++){

                    int nr = r + dir[j][0];
                    int nc = c + dir[j][1];

                    if(nr >= 0 && nr < row &&
                       nc >= 0 && nc < col &&
                       grid[nr][nc] == 1){

                        grid[nr][nc] = 2;

                        q.offer(new int[]{nr, nc});

                        fresh--;
                    }
                }
            }

            count++;
        }

        return fresh == 0 ? count : -1;
    }
}