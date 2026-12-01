class Solution {
    public int countComponents(int n, int[][] edges) {

        int count = 0;
        boolean [] visited = new boolean[n];
        List<List<Integer>> adj = new ArrayList<>();

        for(int i = 0; i<n; i++){
            adj.add(new ArrayList<>());
        }
        for(int [] edge : edges){
            adj.get(edge[0]).add(edge[1]);
            adj.get(edge[1]).add(edge[0]);
        }
        
        for(int i = 0; i<n ;i ++){

            if(!visited[i]){
                count ++;
                findConnectedComponenets(i,adj,visited);
            }
        }

        return count;

    }

    public void findConnectedComponenets (int start,List<List<Integer>> adj,boolean[] visited ){
        Deque <Integer> stack = new ArrayDeque <> ();

        visited[start] = true;
        stack.push(start);

        while( !stack.isEmpty()){
            int node = stack.pop();
            for(int neighbour : adj.get(node)){

                if(!visited[neighbour]){
                    visited[neighbour] = true;
                    stack.push(neighbour);
                }
            }
        }
    }
}
