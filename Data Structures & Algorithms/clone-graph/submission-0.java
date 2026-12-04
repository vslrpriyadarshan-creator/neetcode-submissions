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

    Map<Node,Node> visited = new HashMap<>();
    Queue<Node> oldNodeQ = new ArrayDeque<>();
    Node start = new Node(node.val);

    visited.put(node,start);
    oldNodeQ.offer(node);

    while(!oldNodeQ.isEmpty()){

        Node current = oldNodeQ.poll();
        for(Node neighbor : current.neighbors){
            if(!visited.containsKey(neighbor)){
                visited.put(neighbor,new Node(neighbor.val));
                oldNodeQ.offer(neighbor);
            }
            Node cCurrent = visited.get(current);
            Node cNeighbor = visited.get(neighbor);
            cCurrent.neighbors.add(cNeighbor);
        }
    }

    return start;
    }
 
}