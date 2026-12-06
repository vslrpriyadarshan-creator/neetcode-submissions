class Solution {
    public boolean isBipartite(int[][] graph) {
        int [] color = new int [graph.length];
        Queue<Integer> q = new ArrayDeque<>();
        Arrays.fill(color,-1);
        for(int i = 0; i< graph.length; i++){
            if(color[i]!= -1) continue;

            color[i] = 0;
            q.offer(i);
            while(! q.isEmpty()){
                int vertex = q.poll();
                for(int neighbor: graph[vertex]){
                    if(color[neighbor] == -1){
                        color[neighbor] = 1 - color[vertex];
                        q.offer(neighbor);
                    }
                    else if(color[vertex] == color[neighbor]) return false;
                    
                }
            }
        }

        return true;

    }
}
