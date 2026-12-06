class Solution {
    public int[] eventualSafeNodes(int[][] graph) {
        int [] outdegree = new int [graph.length];
        List<List<Integer>> reversAdj = new ArrayList<>();
        Queue<Integer> q = new ArrayDeque<>();
        List<Integer> safe = new ArrayList<>();
        for (int i = 0 ; i< graph.length; i++){
            reversAdj.add(new ArrayList<>());
        }
        for (int i = 0 ; i < graph.length; i++){
            for(int j = 0; j < graph[i].length; j++){
                reversAdj.get(graph[i][j]).add(i);
            }
            outdegree[i] = graph[i].length;

            if(outdegree[i] == 0) {q.offer(i); safe.add(i);}
        }

        while(! q.isEmpty()){

            int vertex = q.poll();
            
            for(int outbound: reversAdj.get(vertex)){
                outdegree[outbound]--;

                if(outdegree[outbound] == 0){
                    safe.add(outbound);
                    q.offer(outbound);
                }
            }
        }

        return safe.stream().sorted().mapToInt(Integer :: intValue).toArray();
    }
}
