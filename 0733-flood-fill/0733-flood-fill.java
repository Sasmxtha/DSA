class Solution {
    public void fill(int[][] image, int i, int j, int color, int target) {

        if(i < 0 || i >= image.length ||
           j < 0 || j >= image[0].length ||
           image[i][j] != target)
            return;

        image[i][j] = color;

        fill(image, i-1, j, color, target);
        fill(image, i+1, j, color, target);
        fill(image, i, j-1, color, target);
        fill(image, i, j+1, color, target);
    }

    public int[][] floodFill(int[][] image, int sr, int sc, int color) {

        int target = image[sr][sc];

        if(target == color)
            return image;

        fill(image, sr, sc, color, target);

        return image;
    }
}