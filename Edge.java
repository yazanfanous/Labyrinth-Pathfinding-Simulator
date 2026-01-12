// Name: Yazan Fanous
// Student Number: 2262198513
// Course: CS2210
// Assignment 5

// Description: Represents an undirected graph edge connecting two nodes with a type


public class Edge {
    private Node u;
    private Node v;
    private int type;

    // Create an edge connecting nodes u and v of the given type
    public Edge(Node u, Node v, int edgeType) {
        this.u = u;
        this.v = v;
        this.type = edgeType;
    }

    // Return the first endpoint of this edge
    public Node firstEndpoint() {
        return u;
    }

    // Return the second endpoint of this edge
    public Node secondEndpoint() {
        return v;
    }

    // Return the type of this edge
    public int getType() {
        return type;
    }

    // Set the type of this edge
    public void setType(int newType) {
        type = newType;
    }

    // Return true if this edge connects the same two nodes as otherEdge
    public boolean equals(Edge otherEdge) {
        if (otherEdge == null) return false;
        Node a1 = u;
        Node b1 = v;
        Node a2 = otherEdge.firstEndpoint();
        Node b2 = otherEdge.secondEndpoint();
        return (a1.equals(a2) && b1.equals(b2)) || (a1.equals(b2) && b1.equals(a2));
    }
}
