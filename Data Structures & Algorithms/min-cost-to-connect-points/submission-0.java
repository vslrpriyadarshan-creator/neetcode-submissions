class Solution {
    public int minCostConnectPoints(int[][] points) { 

        List<List<int[]>> adj = new ArrayList<>();
        int mst = 0;
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b) -> Integer.compare(a[1],b[1]));
        boolean[] visited = new boolean[points.length];

        for(int i =0; i< points.length; i++){
            adj.add(new ArrayList<>());
        }

        for(int i = 0; i< points.length; i++ ){
            for(int j = i+1;j< points.length; j++){
                int weight = findDistance(points[i],points[j]);
                adj.get(i).add(new int [] {j,weight});
                adj.get(j).add(new int [] {i,weight});
            }
        }

        for(int[] neighbor: adj.get(0)){
            pq.offer(neighbor);
        }
        visited[0]= true;

        while(!pq.isEmpty()){
            int[] currentSmallestWeighedNode = pq.poll();

            if(!visited[currentSmallestWeighedNode[0]]){
                visited[currentSmallestWeighedNode[0]] = true;
                mst+=currentSmallestWeighedNode[1];
                for(int [] neighbor: adj.get(currentSmallestWeighedNode[0])){
                    pq.offer(neighbor);
                }
            }
        }

        return mst;

        
    }

    private int findDistance(int[] u,int[] v){

        return Math.abs(u[0]-v[0])+Math.abs(u[1]-v[1]);
    }
}
