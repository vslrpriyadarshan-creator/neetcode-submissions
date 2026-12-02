class Solution {
    int startColor;
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        startColor = image[sr][sc];
        doFloodFill(image,sr,sc,color);

        return image;
    }

    private void doFloodFill(int[][] image, int sr, int sc, int color){
        if(sr < 0 || sc < 0 || sr >= image.length || sc >= image[sr].length) return;
        if(image[sr][sc] != startColor  || image[sr][sc] == color) return;

        image[sr][sc] = color;

        doFloodFill(image,sr-1,sc,color);
        doFloodFill(image,sr+1,sc,color);
        doFloodFill(image,sr,sc-1,color);
        doFloodFill(image,sr,sc+1,color);
    }
}