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
                int weight = Math.abs(points[i][0]-points[j][0])+Math.abs(points[i][1]-points[j][1]);
                adj.get(i).add(new int [] {j,weight});
                adj.get(j).add(new int [] {i,weight});
            }
        }

        //for(int[] neighbor: adj.get(0)){
            //pq.offer(neighbor);
        //}
        pq.offer(new int[]{0,0});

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
}
