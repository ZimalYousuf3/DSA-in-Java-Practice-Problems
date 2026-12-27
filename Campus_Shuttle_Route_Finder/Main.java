public class Main {
    public static void main (String[] args) {
        Graph g = new Graph(7);

        g.addEdge(0, 1, 7);
        g.addEdge(0, 2, 2);
        g.addEdge(1, 3, 2);
        g.addEdge(1, 2, 3);
        g.addEdge(2, 4, 6);
        g.addEdge(3, 5, 4);
        g.addEdge(4, 5, 1);
        g.addEdge(5, 6, 3);

        g.display();
        g.bfs(0);
        g.dfs(0);   
    }
}