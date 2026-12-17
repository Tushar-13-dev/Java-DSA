import java.util.*;

public class BFSDirectedGraph {

    // Function to perform BFS traversal
    static void bfs(int startVertex, List<List<Integer>> graph, int vertices) {

        // Array to keep track of visited vertices
        boolean[] visited = new boolean[vertices];

        // Queue for BFS
        Queue<Integer> queue = new LinkedList<>();

        // Mark the starting vertex as visited
        visited[startVertex] = true;
        queue.add(startVertex);

        System.out.println("Nodes reachable from vertex " + startVertex + " are:");

        // BFS Traversal
        while (!queue.isEmpty()) {

            int current = queue.poll();
            System.out.print(current + " ");

            // Visit all adjacent vertices
            for (int neighbor : graph.get(current)) {

                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.add(neighbor);
                }
            }
        }
    }

    public static void main(String[] args) {

        int vertices = 6;

        // Create adjacency list
        List<List<Integer>> graph = new ArrayList<>();

        for (int i = 0; i < vertices; i++) {
            graph.add(new ArrayList<>());
        }

        // Adding directed edges
        graph.get(0).add(1);
        graph.get(0).add(2);
        graph.get(1).add(3);
        graph.get(2).add(4);
        graph.get(3).add(5);

        int startVertex = 0;

        // Call BFS function
        bfs(startVertex, graph, vertices);
    }
}
