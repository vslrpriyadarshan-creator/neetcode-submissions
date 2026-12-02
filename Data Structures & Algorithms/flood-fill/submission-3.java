class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {

        doFloodFill(image,sr,sc,color,image[sr][sc]);

        return image;
    }

    private void doFloodFill(int[][] image, int sr, int sc, int color, int startColor){
        if(sr < 0 || sc < 0 || sr >= image.length || sc >= image[sr].length) return;
        if(image[sr][sc] != startColor  || image[sr][sc] == color) return;

        image[sr][sc] = color;

        doFloodFill(image,sr-1,sc,color,startColor);
        doFloodFill(image,sr+1,sc,color,startColor);
        doFloodFill(image,sr,sc-1,color,startColor);
        doFloodFill(image,sr,sc+1,color,startColor);
    }
}