/*
Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
    public Node cloneGraph(Node node) {

    if( node == null){
        return null;
    }
    if(node.neighbors == null) return new Node();

    Map<Node,Node> visited = new HashMap<>();
    Queue<Node> oldNodeQ = new ArrayDeque<>();

    visited.put(node,new Node(node.val));
    oldNodeQ.offer(node);

    while(!oldNodeQ.isEmpty()){

        Node current = oldNodeQ.poll();
        for(Node neighbor : current.neighbors){
            if(!visited.containsKey(neighbor)){
                visited.put(neighbor,new Node(neighbor.val));
                oldNodeQ.offer(neighbor);
            }
            visited.get(current).neighbors.add(visited.get(neighbor));

        }
    }

    return visited.get(node);
    }
 
}