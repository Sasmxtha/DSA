class Solution {
    int[][] grid;
    int i,j;
    int count(int x,int y){
        if(x>-1 && x<i && y>-1 && y<j){
            if(grid[x][y]==1){
                grid[x][y]=2;   
                return 1+count(x-1,y)+count(x+1,y)+count(x,y-1)+count(x,y+1);
            }
            return 0;
        }
        return 0;
    }
    public int maxAreaOfIsland(int[][] grid) {
        this.grid=grid;
        i=grid.length;
        j=grid[0].length;
        int max=0;
        for(int x=0;x<i;x++){
            for(int y=0;y<j;y++){
                if(grid[x][y]==1)
                max=Math.max(max,count(x,y));
            }
        }
        return max;
    }
}