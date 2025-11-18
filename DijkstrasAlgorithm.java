import java.util.*;

public class DijkstrasAlgorithm {

    // Edge class to represent a directed edge with weight
    public static class Edge {
        int src, dest, weight;
        Edge(int src, int dest, int weight) {
            this.src = src;
            this.dest = dest;
            this.weight = weight;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input number of vertices
        System.out.print("Enter the number of vertices: ");
        int vertices = sc.nextInt();
        if (vertices <= 0) {
            System.out.println("Number of vertices must be positive.");
            sc.close();
            return;
        }

        // Input number of edges
        System.out.print("Enter the number of edges: ");
        int edgesCount = sc.nextInt();
        if (edgesCount < 0) {
            System.out.println("Number of edges cannot be negative.");
            sc.close();
            return;
        }

        List<Edge> edges = new ArrayList<>();
        // Input edge details
        for (int i = 0; i < edgesCount; i++) {
            System.out.println("Enter source, destination, and weight for edge " + (i + 1) + ":");
            int src = sc.nextInt();
            int dest = sc.nextInt();
            int weight = sc.nextInt();

            if (src < 0 || src >= vertices || dest < 0 || dest >= vertices) {
                System.out.println("Invalid vertex index! Must be between 0 and " + (vertices - 1));
                sc.close();
                return;
            }
            edges.add(new Edge(src, dest, weight));
        }

        // Input source vertex
        System.out.print("Enter the source vertex: ");
        int source = sc.nextInt();
        if (source < 0 || source >= vertices) {
            System.out.println("Invalid source vertex.");
            sc.close();
            return;
        }

        // Run Dijkstra's algorithm
        dijkstra(vertices, edges, source);

        sc.close();
    }

    // Dijkstra's Algorithm Implementation
    public static void dijkstra(int vertices, List<Edge> edges, int source) {
        int[] distances = new int[vertices];
        Arrays.fill(distances, Integer.MAX_VALUE);
        distances[source] = 0;

        boolean[] processed = new boolean[vertices];

        // Process all vertices
        for (int i = 0; i < vertices - 1; i++) {
            int u = minDistanceVertex(distances, processed);
            if (u == -1) break; // Remaining vertices are unreachable
            processed[u] = true;

            // Relax all adjacent edges of u
            for (Edge edge : edges) {
                if (edge.src == u && !processed[edge.dest] && distances[u] != Integer.MAX_VALUE
                        && distances[u] + edge.weight < distances[edge.dest]) {
                    distances[edge.dest] = distances[u] + edge.weight;
                }
            }
        }
        

        // Print shortest distances from source
        System.out.println("\nVertex\tDistance from Source");
        for (int i = 0; i < vertices; i++) {
            String dist = (distances[i] == Integer.MAX_VALUE) ? "Infinity" : String.valueOf(distances[i]);
            System.out.println(i + "\t\t" + dist);
        }
    }

    // Helper method to find the unprocessed vertex with minimum distance
    public static int minDistanceVertex(int[] distances, boolean[] processed) {
        int minDistance = Integer.MAX_VALUE;
        int minIndex = -1;
      
        for (int v = 0; v < distances.length; v++) {
            if (!processed[v] && distances[v] <= minDistance) {
                minDistance = distances[v];
                minIndex = v;
            }

        }
        return minIndex;
    }
}

