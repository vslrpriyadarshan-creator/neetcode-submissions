class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        int [] parent = new int [edges.length+1];
        int [] result = new int [2];
        for(int i = 1; i <parent.length; i++){
            parent[i] = i;
        }

        for(int i = 0; i< edges.length; i++){
            int findU = find(edges[i][0],parent);
            int findV = find(edges[i][1],parent);

            if(findV == findU){
                return edges[i];
            }
            parent[findV] = findU;

        }
        return new int [0];
    }

    private int find(int x, int [] parent){
        if(parent[x] == x){
            return x;
        }

        return parent[x] = find(parent[x],parent);
    }
}
