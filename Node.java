// Name: Yazan Fanous
// Student Number: 2262198513
// Course: CS2210
// Assignment 5

// Description: Represents a graph node storing a name and marked state


public class Node {
    private int name;
    private boolean marked;

    // Create an unmarked node with the given name
    public Node(int nodeName) {
        name = nodeName;
        marked = false;
    }

    // Return the name of this node
    public int getName() {
        return name;
    }

    // Set this node's mark value
    public void setMark(boolean mark) {
        marked = mark;
    }

    // Return the mark value of this node
    public boolean getMark() {
        return marked;
    }

    // Return true if this node has the same name as otherNode
    public boolean equals(Node otherNode) {
        if (otherNode == null) return false;
        return name == otherNode.name;
    }
}
