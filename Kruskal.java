import java.util.*;

class Edge {
    int v1;
    int v2;
    int cost;

    Edge(int v1, int v2, int cost) {
        this.v1 = v1;
        this.v2 = v2;
        this.cost = cost;
    }
}

public class Kruskal {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Edge> edges = new ArrayList<>();

        // Input number of vertices
        System.out.print("Enter the number of vertices: ");
        int totalVertices = sc.nextInt();
        if (totalVertices <= 0) {
            System.out.println("Number of vertices must be positive.");
            sc.close();
            return;
        }

        // Input number of edges
        System.out.print("Enter the number of edges: ");
        int totalEdges = sc.nextInt();
        if (totalEdges < 0) {
            System.out.println("Number of edges cannot be negative.");
            sc.close();
            return;
        }

        // Input all edges
        for (int i = 0; i < totalEdges; i++) {
            System.out.print("Enter source node for edge " + (i + 1) + ": ");
            int v1 = sc.nextInt();
            System.out.print("Enter destination node for edge " + (i + 1) + ": ");
            int v2 = sc.nextInt();
            System.out.print("Enter cost for edge " + (i + 1) + ": ");
            int cost = sc.nextInt();

            if (v1 < 0 || v1 >= totalVertices || v2 < 0 || v2 >= totalVertices) {
                System.out.println("Invalid vertex index! Must be between 0 and " + (totalVertices - 1));
                sc.close();
                return;
            }

            edges.add(new Edge(v1, v2, cost));
        }

        // Print unsorted edges
        System.out.println("\nUnsorted Edges:");
        for (Edge edge : edges) {
            System.out.println("Src: " + edge.v1 + " Des: " + edge.v2 + " Cost: " + edge.cost);
        }
        // Sort edges by cost
        Collections.sort(edges, Comparator.comparingInt(edge -> edge.cost));
        System.out.println("\nSorted Edges:");
        for (Edge edge : edges) {
            System.out.println("Src: " + edge.v1 + " Des: " + edge.v2 + " Cost: " + edge.cost);
        }

        // Initialize MST and components (for union-find)
        List<Edge> mst = new ArrayList<>();
        List<Set<Integer>> components = new ArrayList<>();
        for (int i = 0; i < totalVertices; i++) {
            Set<Integer> component = new HashSet<>();
            component.add(i);
            components.add(component);
        }

        // Kruskal's Algorithm: pick edges and merge components
        for (Edge edge : edges) {
            int v1 = edge.v1;
            int v2 = edge.v2;
            Set<Integer> comp1 = null, comp2 = null;

            for (Set<Integer> comp : components) {
                if (comp.contains(v1)) comp1 = comp;
                if (comp.contains(v2)) comp2 = comp;
            }

            if (comp1 != null && comp2 != null && comp1 != comp2) {
                mst.add(edge);             // Add edge to MST
                comp1.addAll(comp2);       // Merge components
                components.remove(comp2);
            }
        }

        // Print MST
        System.out.println("\nMinimum Spanning Tree (MST):");
        for (Edge edge : mst) {
            System.out.println("Src: " + edge.v1 + " Des: " + edge.v2 + " Cost: " + edge.cost);
        }

        sc.close();
    }
}
