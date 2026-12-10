class Solution {
    private final Node[] visited = new Node[101];

    public Node cloneGraph(Node node) {
        if (node == null) {
            return null;
        }
        if (visited[node.val] != null) {
            return visited[node.val];
        }

        Node copy = new Node(node.val, new ArrayList<>(node.neighbors.size()));
        visited[node.val] = copy;

        for (Node next : node.neighbors) {
            copy.neighbors.add(cloneGraph(next));
        }

        return copy;
    }
}