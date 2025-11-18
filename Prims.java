import java.util.*;
class Edge implements Comparable<Edge> {
    int v1, v2, len;
    Edge(int v1, int v2, int len) {
        this.v1 = v1;
        this.v2 = v2;
        this.len = len;
    }
    public int compareTo(Edge other){
        return Integer.compare(this.len,other.len);
    }
}

public class Prims {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Edge> edges = new ArrayList<>();

        // Input number of vertices
        System.out.print("Enter the number of vertices: ");
        int totalVertices = sc.nextInt();
        while (totalVertices <= 0) {
            System.out.println("Number of vertices must be positive. Enter again: ");
           totalVertices=sc.nextInt();
        }
        if(totalVertices==1){
            System.out.println("Only one vertex is present. therefore mst contains only one node");
            sc.close();
            return;
        }
        if(totalVertices==2){
            System.out.println("2 vertices are either disconnected or only 1 edge between them");
            sc.close();
            return;

        }

        // Input number of edges
        System.out.print("Enter the number of edges: ");
        int totalEdges = sc.nextInt();
        while (totalEdges < 0 ) {
            System.out.println("Number of edges cannot be negative or greater than no of vertices");
            totalEdges = sc.nextInt();
        }

        // Input all edges
        for (int i = 0; i < totalEdges; i++) {
            int v1, v2, len;
            
            do {
                System.out.println("Enter edge " + (i + 1));
                System.out.print("Enter source node: ");
                v1 = sc.nextInt();
                System.out.print("Enter destination node: ");
                v2 = sc.nextInt();
                System.out.print("Enter length of edge: ");
                len = sc.nextInt();

                if (v1 < 0 || v1 >= totalVertices || v2 < 0 || v2 >= totalVertices) {
                    System.out.println("Invalid vertex index! Must be between 0 and " + (totalVertices - 1));
                }
            } while (v1 < 0 || v1 >= totalVertices || v2 < 0 || v2 >= totalVertices);
           
            edges.add(new Edge(v1, v2, len));



        }

        // Print all edges
        System.out.println("\nEdges:");
        for (Edge edge : edges) {
            System.out.println("Src: " + edge.v1 + ", Dest: " + edge.v2 + ", Len: " + edge.len);
        }

        // Input starting vertex
        System.out.print("\nEnter starting vertex number: ");
        int startingVertex = sc.nextInt();
        while (startingVertex < 0 || startingVertex >= totalVertices) {
            System.out.println("Invalid starting vertex. Enter again");
            startingVertex = sc.nextInt();

           
        }

        // Lists to store selected MST vertices and edges
        Set<Integer> selectedVertices = new HashSet<>();
        List<Edge> selectedEdges = new ArrayList<>();
        selectedVertices.add(startingVertex);

        long totalMSTWeight=0;

        // Prim's algorithm loop
        while (selectedVertices.size() < totalVertices) {
            List<Edge> availEdges = new ArrayList<>();

            // Collect all edges that connect MST to non-MST vertices
            for (Edge edge : edges) {
                boolean v1In = selectedVertices.contains(edge.v1);
                boolean v2In = selectedVertices.contains(edge.v2);

                // Add edge if one vertex is in MST and the other is not
                if (v1In != v2In) {
                    // For consistency, always treat the MST vertex as v1
                    if (v2In) {
                         availEdges.add(new Edge(edge.v2, edge.v1, edge.len));
                    } else {
                         availEdges.add(edge);
                    }
                }

               
            }

            if (availEdges.isEmpty()) {
                System.out.println("Graph is disconnected");
                break;
            } // Disconnected graph

            // Pick the edge with minimum length
            availEdges.sort(Comparator.comparingInt(e -> e.len));
            Edge minEdge = availEdges.get(0);

            selectedVertices.add(minEdge.v2);
            selectedEdges.add(minEdge);
            totalMSTWeight += minEdge.len;
            
        }

        // Print MST
        System.out.println("\n*** Edges in the Final Minimum Spanning Tree ***");
        if (selectedVertices.size() == totalVertices) {
             for (Edge edge : selectedEdges) {
                System.out.println("Src: " + edge.v1 + ", Dest: " + edge.v2 + ", Len: " + edge.len);
            }
             System.out.println("Total MST Weight: " + totalMSTWeight);
        } else {
            System.out.println("A Minimum Spanning Forest was found (Graph is disconnected).");
        }
        

        sc.close();
    }
}
