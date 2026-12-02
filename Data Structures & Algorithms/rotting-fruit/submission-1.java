class Solution {
    public int orangesRotting(int[][] grid) {

        Queue<int[]> queue = new ArrayDeque<>();
        int totalFruit = 0;
        int min = 0;

        for(int r = 0; r< grid.length; r++){
            for(int c = 0; c< grid[r].length; c++){
                if( grid[r][c] == 2){
                    queue.offer(new int [] {r,c});
                }
                else if(grid[r][c] == 1){
                    totalFruit++;
                }
            }
        }

        while(!queue.isEmpty()&& totalFruit>0 ){

            int size = queue.size();

            for(int i = 0; i < size; i++){

                int [] cp = queue.poll();
                if(isValid(cp[0]-1,cp[1],grid)){
                    totalFruit--;
                    grid[cp[0]-1][cp[1]] = 2;
                    queue.offer(new int []{cp[0]-1,cp[1]});
                }

                if(isValid(cp[0]+1,cp[1],grid)){
                    totalFruit--;
                    grid[cp[0]+1][cp[1]] = 2;
                    queue.offer(new int []{cp[0]+1,cp[1]});
                }

                if(isValid(cp[0],cp[1]-1,grid)){
                    totalFruit--;
                    grid[cp[0]][cp[1]-1] = 2;
                    queue.offer(new int []{cp[0],cp[1]-1});
                }

                if(isValid(cp[0],cp[1]+1,grid)){
                    totalFruit--;
                    grid[cp[0]][cp[1]+1] = 2;
                    queue.offer(new int []{cp[0],cp[1]+1});
                }
            }
            min++;
        }
        System.out.println(totalFruit + " " + min);
        return totalFruit>0 ? -1 : min;
    }

    private boolean isValid(int r, int c, int [][] grid){

        return r>= 0 && c>= 0 && r< grid.length && c< grid[r].length 
            && (grid[r][c] != 0 && grid[r][c] !=2);
    }
}
