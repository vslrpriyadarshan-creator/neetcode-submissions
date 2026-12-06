class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        
        List<List<int[]>> adj = new ArrayList<>();
        int [] dist = new int [n+1];
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)-> Integer.compare(a[1],b[1]));
        int minTimeToReachAllNodes = 0;

        for(int i = 0; i<=n; i++){
            adj.add(new ArrayList<>());
        }

        for(int i = 0; i<times.length; i++){
            adj.get(times[i][0]).add(new int[]{times[i][1],times[i][2]});
        }
        Arrays.fill(dist,Integer.MAX_VALUE);

        dist[k]=0;
        pq.offer(new int [] {k,0});

        while(!pq.isEmpty()){
            int[] node = pq.poll();
            int currentNode = node[0];
            int currentWeight = node[1];

            if(currentWeight > dist[currentNode]) continue;

            for(int[] neighbor : adj.get(currentNode)){
                int newWeight = currentWeight + neighbor[1];

                if(newWeight < dist[neighbor[0]]){
                    dist[neighbor[0]] = newWeight;
                    pq.offer(new int [] {neighbor[0],newWeight});
                }
            }
        }

        for(int i = 1; i<dist.length; i++){
            if(dist[i] == Integer.MAX_VALUE) return -1;
            minTimeToReachAllNodes = Math.max(minTimeToReachAllNodes,dist[i]);
        }

        return minTimeToReachAllNodes;
    }
}
