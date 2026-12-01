class Solution {
    public int[][] floodFill(int[][] image, int r, int c, int color) {
        int orig = image[r][c];
        if (orig == color) return image;
        dfs(image, r, c, orig, color);
        return image;
    }

    public void dfs(int[][] image, int i, int j, int orig, int color) {
        if (i < 0 || i >= image.length || j < 0 || j >= image[0].length|| image[i][j] != orig) {
            return;
        }
        image[i][j] = color;
        dfs(image, i + 1, j, orig, color);
        dfs(image, i - 1, j, orig, color);
        dfs(image, i, j + 1, orig, color);
        dfs(image, i, j - 1, orig, color);
    }
}   
