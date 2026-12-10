
class Solution {
    public int minCostConnectPoints(int[][] points) {

        int n = points.length;

        if (n <= 1) return 0;

        boolean[] visited = new boolean[n];

        // {vertex, edgeWeight}
        PriorityQueue<int[]> pq =
            new PriorityQueue<>(
                (a, b) -> Integer.compare(a[1], b[1])
            );

        // Start from vertex 0 with weight 0
        pq.offer(new int[]{0, 0});

        int mst = 0;
        int visitedCount = 0;

        while (!pq.isEmpty() && visitedCount < n) {

            // Get the minimum-weight candidate
            int[] current = pq.poll();

            int node = current[0];
            int weight = current[1];

            // Ignore already visited vertices
            if (visited[node]) continue;

            // Include this vertex in MST
            visited[node] = true;
            visitedCount++;
            mst += weight;

            // Calculate edges from this vertex to all unvisited vertices
            for (int next = 0; next < n; next++) {

                if (visited[next]) continue;

                int edgeWeight =
                    Math.abs(points[node][0] - points[next][0]) +
                    Math.abs(points[node][1] - points[next][1]);

                pq.offer(new int[]{next, edgeWeight});
            }
        }

        return mst;
    }
}
