public class Graph {
    int V;
    Node[] adj;

    Graph (int V) {
        this.V = V;
        adj = new Node[V];
    }

    void addEdge(int u, int v, int weight) {
        Node a = new Node(v, weight);
        a.next = adj[u];
        adj[u] = a;

        Node b = new Node(u, weight);
        b.next = adj[v];
        adj[v] = b;
    }

    void display() {
        for(int i = 0 ; i < V ; i++) {
            System.out.print(i + " -> ");

            Node temp = adj[i];
            while  (temp != null) {
                System.out.print(temp.data + " -> ");
                temp = temp.next;
            }
            System.out.println("null");
        }
    }

    void bfs(int start) {
        boolean[] visited = new boolean[V];
        int[] queue = new int[V];
        int front = 0;
        int rear = 0;

        visited[start] = true;
        queue[rear] = start;
        rear++;

        System.out.print("BFS from " + start + ": ");

        while (front < rear) {
            int u = queue[front];
            front++;

            System.out.print(u + " ");

            Node temp = adj[u];
            while (temp != null) {
                int v = temp.data;

                if (!visited[v]) {
                    visited[v] = true;
                    queue[rear] = v;
                    rear++;
                }
                temp = temp.next;
            }
        }
        System.out.println();
    }

    void dfs(int start) {
        boolean[] visited = new boolean [V];
        System.out.print("DFS from " + start + ": ");
        dfsVisited(start, visited);
        System.out.println();
    }

    void dfsVisited(int u, boolean[] visited) {
        visited[u] = true;
        System.out.print(u + " ");

        Node temp = adj[u];
        while (temp != null) {
            int v = temp.data;

            if (!visited[v]) {
                dfsVisited(v, visited);
            }
            temp = temp.next;
        }
    }

    int findNearest(int[] dist, boolean[] visited) {
        int nearest = -1;

        for (int i = 0; i < V; i++){
            if (!visited[i]){
                if (nearest == -1 || dist[i] < dist[nearest]) {
                    nearest = i;
                }
            }
        }
        return nearest;
    }

    void dijkstra(int start) {
        int[] dist = new int[V];
        boolean[] visited = new boolean[V];

        // Initialize distances to infinity
        for (int i = 0; i < V; i++) {
            dist[i] = 9999;
        }

        dist[start] = 0;

        for (int count = 0; count < V ; count++) {
            int u = findNearest(dist, visited);
            visited[u] = true;

            // Look at neighbors of u
            Node temp = adj[u];

            while (temp != null) {
                int v = temp.data;
                int weight = temp.weight;

                int newDist = dist[u] + weight;

                if (newDist < dist[v]) {
                    dist[v] = newDist;
                }
                temp = temp.next;
            }
        }
        for (int i = 0; i < V; i++) {
            System.out.println("Distance from " + start + " to " + i + ": " + dist[i]);
        }
    }
}
