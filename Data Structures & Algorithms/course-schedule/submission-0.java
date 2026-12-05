class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj = new ArrayList<>();
        int [] indegree = new int [numCourses];
        Queue<Integer> q = new ArrayDeque <>();
        List<Integer> topologicalOrder = new ArrayList<>();

        for(int i = 0 ; i<numCourses; i++){
            adj.add(new ArrayList<>());
        }

        for(int i =0; i< prerequisites.length; i++){

            adj.get(prerequisites[i][1]).add(prerequisites[i][0]);
            indegree[prerequisites[i][0]]++;

        }

        for(int i = 0; i<indegree.length; i++ ){

            if(indegree[i]== 0){
                q.offer(i);
            }
            
        }

        while(!q.isEmpty()){

            int vertex = q.poll();
            
            for(int neighbor : adj.get(vertex)){

                indegree[neighbor]--;

                if(indegree[neighbor] == 0){

                    q.offer(neighbor);
                }
            }
            topologicalOrder.add(vertex);
        }

        return topologicalOrder.size() == numCourses;
    }
}
