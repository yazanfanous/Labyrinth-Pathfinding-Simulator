// Name: Yazan Fanous
// Student Number: 2262198513
// Course: CS2210
// Assignment 5

// Description: Adjacency matrix implementation of an undirected graph


import java.util.ArrayList;

public class UndirectedGraph implements UndirectedGraphADT {
    private int size;
    private Node[] nodes;
    private Edge[][] edges;

    // Create an undirected graph with n nodes and no edges
    public UndirectedGraph(int n) {
        size = n;
        nodes = new Node[n];
        for (int i = 0; i < n; i++) nodes[i] = new Node(i);
        edges = new Edge[n][n];
    }

    // Throw exception if index is invalid
    private void checkNodeIndex(int name) throws GraphException {
        if (name < 0 || name >= size) throw new GraphException("Invalid node");
    }

    // Throw exception if node is null or its index invalid
    private void checkNode(Node node) throws GraphException {
        if (node == null) throw new GraphException("Null node");
        checkNodeIndex(node.getName());
    }

    // Insert an edge of given type between u and v
    public void insertEdge(Node nodeu, Node nodev, int type) throws GraphException {
        checkNode(nodeu);
        checkNode(nodev);
        int u = nodeu.getName();
        int v = nodev.getName();
        if (edges[u][v] != null) throw new GraphException("Edge already exists");
        Edge e = new Edge(nodeu, nodev, type);
        edges[u][v] = e;
        edges[v][u] = e;
    }

    // Return the node with the given name
    public Node getNode(int u) throws GraphException {
        checkNodeIndex(u);
        return nodes[u];
    }

    // Return all edges incident on u or null if none
    public ArrayList<Edge> incidentEdges(Node u) throws GraphException {
        checkNode(u);
        int name = u.getName();
        ArrayList<Edge> list = new ArrayList<Edge>();
        for (int v = 0; v < size; v++) {
            if (edges[name][v] != null) list.add(edges[name][v]);
        }
        return list.isEmpty() ? null : list;
    }

    // Return the edge connecting u and v
    public Edge getEdge(Node u, Node v) throws GraphException {
        checkNode(u);
        checkNode(v);
        Edge e = edges[u.getName()][v.getName()];
        if (e == null) throw new GraphException("No edge");
        return e;
    }

    // Return true if u and v are adjacent
    public boolean areAdjacent(Node u, Node v) throws GraphException {
        checkNode(u);
        checkNode(v);
        return edges[u.getName()][v.getName()] != null;
    }
}
