import java.util.*;

class Node implements Comparable<Node>{
    int[][] reducedMatrix; 
    int cost; 
    int level;
    int vertex; 
    List<Integer> path; 

    Node(int[][] matrix, List<Integer> path, int level, int vertex, int cost) {
        this.reducedMatrix = matrix;
        this.path = path;
        this.level = level;
        this.vertex = vertex;
        this.cost = cost;
    }

    @Override // Good practice to include this annotation
    public int compareTo(Node other){
        return this.cost - other.cost;
        // Min-heap based on cost 
    }
}

public class SimpleTSP_LCBB {
    
    static final int INF = 9999;

    public static void main(String[] args){
           // Asymmetric cost matrix (directed graph)
           int[][] cost = {
                {INF, 10, 15, 20},
                {12, INF, 35, 25},
                {17, 25, INF, 30},
                {20, 45, 31, INF}
        };
        System.out.println("TSP using Least Cost Branch and Bound\n");
        solveTSP(cost);
    }

    static void solveTSP(int[][] costMatrix){
        int n= costMatrix.length;
        
        // Step 1: Initial reduction of cost matrix
        int[][] reducedMatrix = copyMatrix(costMatrix);
        int cost = reduceMatrix(reducedMatrix); 
        
        // Step 2: Create root node (starting from city 0)
        List<Integer> path = new ArrayList<>();
        path.add(0);
        Node root= new Node(reducedMatrix,path,0,0,cost);
        
        // Step 3: Use a priority queue
        PriorityQueue<Node> pq= new PriorityQueue<>();
        pq.add(root);

        int minCost=INF;
        List<Integer> bestPath =  null;
        
        while(!pq.isEmpty()){
            
            Node current = pq.poll();
            
            // Check if all cities are visited
            if(current.level==n-1){
               
                current.path.add(0); // Complete the tour
                int totalCost = current.cost + costMatrix[current.vertex][0];

                if(totalCost < minCost){
                    minCost = totalCost;
                    bestPath = current.path;
                }
                continue; 
            }
            
            // Step 4: Branching - Expand current node
            for(int j=0; j < n ; j++){
                // Check for valid edge i -> j
                if(current.reducedMatrix[current.vertex][j]!=INF){
                    int[][] childMatrix = copyMatrix(current.reducedMatrix);

                    // Elimination: Mark all edges from 'current.vertex' and to 'j' as INF
                    for(int k=0;k<n;k++){
                       childMatrix[current.vertex][k]=INF; // Row i = ∞
                       childMatrix[k][j]=INF;              // Column j = ∞
                    }
                    childMatrix[j][0]=INF; // Prevent immediate return to start

                    // *** CRITICAL CORRECTION: Logic moved outside the k-loop ***
                    
                    // Calculate lower bound (cost = parent's lower bound + reduced_cost(i,j) + new_reduction_sum)
                    int newCost = current.cost + current.reducedMatrix[current.vertex][j];
                    int reductionCost = reduceMatrix(childMatrix); // Re-reduce the child matrix
                    int totalCost = newCost + reductionCost;

                    // Create and add child node
                    List<Integer> newPath = new ArrayList<>(current.path);
                    newPath.add(j);
                    Node child = new Node(childMatrix, newPath, current.level + 1, j, totalCost);
                    pq.add(child);
                }
            }
        }

        // Final result printing (correctly placed outside the while loop)
        System.out.println("Minimum Tour Cost: " + minCost);
        System.out.println("Tour Path: " + bestPath);
    }

    // Utility to reduce matrix and find lower bound
    static int reduceMatrix(int[][] matrix){
        // *** CRITICAL CORRECTION: Define n locally ***
        int n = matrix.length;
        int reductionCost =0;
        
        // Row reduction
        for(int i=0;i<n;i++){
            int rowMin = INF;
            for(int j=0;j<n;j++){
                rowMin=Math.min(rowMin,matrix[i][j]);
            }
            if(rowMin!=INF && rowMin >0){
                reductionCost += rowMin;
                for(int j=0;j<n;j++){
                    if(matrix[i][j]!=INF){
                        matrix[i][j] -= rowMin;
                    }
                }
            }
        }
        
        // Column reduction
        for (int j = 0; j < n; j++) {
            int colMin = INF;
            for (int i = 0; i < n; i++)
                colMin = Math.min(colMin, matrix[i][j]);
            if (colMin != INF && colMin > 0) {
                reductionCost += colMin;
                for (int i = 0; i < n; i++)
                    if (matrix[i][j] != INF)
                        matrix[i][j] -= colMin;
            }
        }

        return reductionCost;
    }

    // Utility to copy a matrix
    static int[][] copyMatrix(int[][] matrix) {
        int n = matrix.length;
        int[][] copy = new int[n][n];
        for (int i = 0; i < n; i++)
            copy[i] = matrix[i].clone();
        return copy;
    }
}