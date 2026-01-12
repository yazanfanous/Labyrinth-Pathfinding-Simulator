// Name: Yazan Fanous
// Student Number: 2262198513
// Course: CS2210
// Assignment 5

// Description: Builds the labyrinth graph from input and finds a valid exit path using DFS and bombs


import java.util.*;
import java.io.*;

public class Solve {
    private UndirectedGraph graph;
    private int width;
    private int length;
    private int blastBombs;
    private int meltBombs;
    private Node entrance;
    private Node exit;

    private static final int CORRIDOR = 1;
    private static final int BRICK = 2;
    private static final int ROCK = 3;
    private static final int METAL = 4;

    // Construct the labyrinth from the input file
    public Solve(String inputFile) throws LabyrinthException {
        BufferedReader in;
        try { in = new BufferedReader(new FileReader(inputFile)); }
        catch (FileNotFoundException e) { throw new LabyrinthException("Input file not found"); }

        try {
            String line;
            line = in.readLine();
            int scale = Integer.parseInt(line.trim());
            line = in.readLine();
            width = Integer.parseInt(line.trim());
            line = in.readLine();
            length = Integer.parseInt(line.trim());
            line = in.readLine();
            blastBombs = Integer.parseInt(line.trim());
            line = in.readLine();
            meltBombs = Integer.parseInt(line.trim());

            int gridRows = 2 * length - 1;
            String[] grid = new String[gridRows];
            for (int i = 0; i < gridRows; i++) {
                line = in.readLine();
                if (line == null) throw new LabyrinthException("Invalid labyrinth file");
                grid[i] = line.trim();
            }

            int numNodes = width * length;
            graph = new UndirectedGraph(numNodes);

            for (int r = 0; r < length; r++) {
                for (int c = 0; c < width; c++) {
                    int idx = r * width + c;

                    char p = grid[2 * r].charAt(2 * c);
                    if (p == 'e') entrance = graph.getNode(idx);
                    else if (p == 'x') exit = graph.getNode(idx);

                    if (c < width - 1) {
                        char h = grid[2 * r].charAt(2 * c + 1);
                        if (h != '*') {
                            int type = edgeTypeForChar(h);
                            if (type != 0) graph.insertEdge(graph.getNode(idx), graph.getNode(idx + 1), type);
                        }
                    }

                    if (r < length - 1) {
                        char vch = grid[2 * r + 1].charAt(2 * c);
                        if (vch != '*') {
                            int type = edgeTypeForChar(vch);
                            if (type != 0) graph.insertEdge(graph.getNode(idx), graph.getNode(idx + width), type);
                        }
                    }
                }
            }

            in.close();
        }
        catch (IOException e) { throw new LabyrinthException("Error reading labyrinth"); }
        catch (GraphException e) { throw new LabyrinthException("Graph construction error"); }
    }

    // Return the edge type for the given character
    private int edgeTypeForChar(char ch) {
        if (ch == '-' || ch == '|') return CORRIDOR;
        if (ch == 'b' || ch == 'B') return BRICK;
        if (ch == 'r' || ch == 'R') return ROCK;
        if (ch == 'm' || ch == 'M') return METAL;
        return 0;
    }

    // Return the labyrinth graph
    public UndirectedGraph getGraph() {
        return graph;
    }

    // Return the index of the entrance node
    public int getEntrance() {
        return entrance == null ? -1 : entrance.getName();
    }

    // Return the index of the exit node
    public int getExit() {
        return exit == null ? -1 : exit.getName();
    }

    // Find a valid path from entrance to exit
    public Iterator<Node> findExit() {
        if (graph == null || entrance == null || exit == null) return null;

        int n = width * length;
        try { for (int i = 0; i < n; i++) graph.getNode(i).setMark(false); }
        catch (GraphException e) { return null; }

        Stack<Node> path = new Stack<Node>();
        entrance.setMark(true);
        path.push(entrance);

        boolean found;
        try { found = dfs(entrance, blastBombs, meltBombs, path); }
        catch (GraphException e) { return null; }

        return found ? path.iterator() : null;
    }

    // DFS search from u using remaining bombs
    private boolean dfs(Node u, int blastLeft, int meltLeft, Stack<Node> path) throws GraphException {
        if (u.equals(exit)) return true;

        ArrayList<Edge> edges = graph.incidentEdges(u);
        if (edges == null) return false;

        for (Edge e : edges) {
            Node a = e.firstEndpoint();
            Node b = e.secondEndpoint();
            Node v = a.equals(u) ? b : a;

            if (v.getMark()) continue;

            int type = e.getType();
            int needBlast = 0;
            int needMelt = 0;

            if (type == BRICK) needBlast = 1;
            else if (type == ROCK) needBlast = 2;
            else if (type == METAL) needMelt = 1;

            if (needBlast <= blastLeft && needMelt <= meltLeft) {
                v.setMark(true);
                path.push(v);

                if (dfs(v, blastLeft - needBlast, meltLeft - needMelt, path)) return true;

                path.pop();
                v.setMark(false);
            }
        }

        return false;
    }
}
