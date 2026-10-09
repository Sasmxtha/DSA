class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        int row=matrix.length;
        int col=matrix[0].length;
        boolean[][] map=new boolean[matrix.length][matrix[0].length];
        char dir='l';
        int i=0;
        int j=0;
        List<Integer> result = new ArrayList<>();
        int res =0;
        while (res < row * col){
            while (dir=='l' && res < row * col){
                    result.add(matrix[i][j]);
                    res++;
                    map[i][j]=true;
                    j++;
                    if(j==col || map[i][j]){
                        j--;
                        i++;
                        dir='d';
                        break;
                    }
            }
            while (dir=='d' && res < row * col){
                    result.add(matrix[i][j]);
                    res++;
                    map[i][j]=true;
                    i++;
                    if(i==row || map[i][j]){
                        i--;
                        j--;
                        dir='r';
                        break;
                    }
            }
            while (dir=='r' && res < row * col){
                    result.add(matrix[i][j]);
                    res++;
                    map[i][j]=true;
                    j--;
                    if(j==-1 || map[i][j]){
                        j++;
                        i--;
                        dir='u';
                        break;
                    }
            }
            while (dir=='u' && res < row * col){
                    result.add(matrix[i][j]);
                    res++;
                    map[i][j]=true;
                    i--;
                    if(i==-1 || map[i][j]){
                        j++;
                        i++;
                        dir='l';
                        break;
                    }
            }
            
        }
        return result;
    }
}