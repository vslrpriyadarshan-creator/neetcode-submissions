class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int startColor = image[sr][sc];
        if (startColor == color) return image;

        Deque<int[]> stack = new ArrayDeque<>();

        image[sr][sc] = color;
        stack.push(new int [] {sr,sc});

        while(!stack.isEmpty()){

            int[] currentPosition = stack.pop();

            int r = currentPosition[0];
            int c = currentPosition[1];

            if(isValid(r-1,c,image,startColor)){
                image[r-1][c] = color;
                stack.push(new int [] {r-1,c});
            }
            if(isValid(r+1,c,image,startColor)){
                image[r+1][c] = color;
                stack.push(new int [] {r+1,c});
            }
            if(isValid(r,c-1,image,startColor)){
                image[r][c-1] = color;
                stack.push(new int [] {r,c-1});
            }
            if(isValid(r,c+1,image,startColor)){
                image[r][c+1] = color;
                stack.push(new int [] {r,c+1});
            }

        }

        return image;
        
    }

    private boolean isValid(int r, int c,int [][] image, int sc){

            if(r >= 0 && c >= 0 && r < image.length 
            && c < image[r].length && image[r][c] == sc){
                return true;
            }

            return false;
    }
}