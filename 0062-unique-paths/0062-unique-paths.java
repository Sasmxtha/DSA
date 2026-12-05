class Solution {
    int[][] mark;
    int count(int x,int y,int m,int n){
        if(x<m && y<n){
            if(x==m-1 && y==n-1)return 1;
            if(mark[x][y]!=-1)return mark[x][y];
            mark[x][y]= count(x+1,y,m,n)+count(x,y+1,m,n);
            return mark[x][y];
        }
        return 0;
    }
    public int uniquePaths(int m, int n) {
        mark=new int[m][n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                mark[i][j]=-1;
            }
        }
        return count(0,0,m,n);
    }
}