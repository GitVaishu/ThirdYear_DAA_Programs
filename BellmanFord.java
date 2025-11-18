import java.util.Scanner;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;

public class BellmanFord {

    // Class to represent an edge with source, destination, and weight
    static class Edge {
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
        int V = sc.nextInt();
        if (V <= 0) {
            System.out.println("Number of vertices must be positive.");
            sc.close();
            return;
        }

        // Input number of edges
        System.out.print("Enter the number of edges: ");
        int E = sc.nextInt();
        if (E < 0) {
            System.out.println("Number of edges cannot be negative.");
            sc.close();
            return;
        }

        Edge[] edges = new Edge[E];
        System.out.println("Enter the edges (source destination weight):");
        for (int i = 0; i < E; i++) {
            int src = sc.nextInt();
            int dest = sc.nextInt();
            int weight = sc.nextInt();

            // Validate vertex indices
            if (src < 0 || src >= V || dest < 0 || dest >= V) {
                System.out.println("Invalid vertex index! Must be between 0 and " + (V - 1));
                sc.close();
                return;
            }

            edges[i] = new Edge(src, dest, weight);
        }

        // Input source vertex
        System.out.print("Enter the source vertex: ");
        int source = sc.nextInt();
        if (source < 0 || source >= V) {
            System.out.println("Invalid source vertex.");
            sc.close();
            return;
        }

        bellmanFord(edges, V, E, source);

        sc.close();
    }

    // Bellman-Ford Algorithm Implementation
    public static void bellmanFord(Edge[] edges, int V, int E, int src) {
        int[] distance = new int[V];
        // The predecessor array stores the parent of a node in the shortest path tree.
        // We use -1 to indicate no predecessor (like for the source node, or unreachable nodes).
        int[] predecessor = new int[V]; 
        
        Arrays.fill(distance, Integer.MAX_VALUE);
        Arrays.fill(predecessor, -1); // Initialize predecessors to -1

        distance[src] = 0;
        predecessor[src] = src; // Source is its own predecessor for path tracing base case

        // Relax all edges (V - 1) times
        for (int i = 1; i < V; i++) {
            for (Edge edge : edges) {
                // Check if the source of the edge has been reached
                if (distance[edge.src] != Integer.MAX_VALUE) { 
                    // Relaxation step
                    if (distance[edge.src] + edge.weight < distance[edge.dest]) {
                        distance[edge.dest] = distance[edge.src] + edge.weight;
                        // Update the predecessor: The path to dest now comes from src
                        predecessor[edge.dest] = edge.src; 
                    }
                }
            }
        }

        // Check for negative-weight cycles
        for (Edge edge : edges) {
            if (distance[edge.src] != Integer.MAX_VALUE &&
                distance[edge.src] + edge.weight < distance[edge.dest]) {
                System.out.println("\n*** WARNING: Graph contains a negative-weight cycle. Shortest paths are undefined. ***");
                return;
            }
        }

        // Print shortest distances and paths
        printResults(src, distance, predecessor, V);
    }

    // Helper function to print results
    public static void printResults(int src, int[] distance, int[] predecessor, int V) {
        System.out.println("\n✅ Shortest Paths from Source Vertex " + src + ":");
        System.out.println("----------------------------------------");
        
        for (int i = 0; i < V; i++) {
            if (distance[i] == Integer.MAX_VALUE) {
                System.out.println("Vertex " + i + ": Infinity (Unreachable)");
            } else {
                System.out.println("Vertex " + i + ": Distance = " + distance[i] + ", Path = " + reconstructPath(predecessor, src, i));
            }
        }
    }

    // Helper function to reconstruct the path using the predecessor array
    public static String reconstructPath(int[] predecessor, int src, int dest) {
        // If the destination is unreachable or the graph has issues
        if (predecessor[dest] == -1) {
            return "Path not found";
        }
        
        // Use a LinkedList for easy path reconstruction (since we trace back from destination)
        LinkedList<Integer> path = new LinkedList<>();
        int current = dest;

        while (current != src) {
            path.addFirst(current);
            // Move back to the predecessor
            current = predecessor[current]; 
            
            // Safety check for cycle (shouldn't happen if cycle check passed, but good practice)
            if (current == -1) {
                // Should only happen if the path is genuinely not found or an issue occurred
                return "Error in path reconstruction"; 
            }
        }
        
        // Add the source vertex
        path.addFirst(src); 
        
        // Convert the list of vertices to a " -> " separated string
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < path.size(); i++) {
            sb.append(path.get(i));
            if (i < path.size() - 1) {
                sb.append(" -> ");
            }
        }
        return sb.toString();
    }
}