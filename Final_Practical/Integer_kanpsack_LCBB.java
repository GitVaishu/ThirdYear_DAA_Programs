package Final_Practical;
import java.util.*;
class Item {
    int profit,weight;
    double ratio;

    Item(int profit,int weight){
        this.profit=profit;
        this.weight=weight;
        this.ratio=(double)profit/weight;
    }

}
//Each node represent partial solution in the decision tree
class Node{
    int level; // which item we are currently deciding on
    int profit; //total profit so far
    int weight; //total weight so far
    double upperBound; //maximum profit possible from this node (optimistic)
    double lowerBound; //minimun profit expected 
}
public class Integer_kanpsack_LCBB {
    static int capacity;
    static Item[] items;
    static int n;
    public static void main(String[] args){
        int[] profits = {40, 30, 50, 10};
        int[] weights = {2, 5, 10, 5};
        capacity = 16;
        n=profits.length;
        items=new Item[n];
        for(int i=0;i<n;i++){
            items[i]=new Item(profits[i], weights[i]);
        }
        //profit-to-weight ratio (descending)
        Arrays.sort(items,(a,b)->Double.compare(b.ratio,a.ratio));
        System.out.println("Items sorted by profit/weight ratio:");
        for (Item it : items)
            System.out.println("Profit: " + it.profit + " Weight: " + it.weight + " Ratio: " + it.ratio);
        int maxProfit=LCBB();
        System.out.println("\nMaximum Profit (0/1 Knapsack using LCBB): " + maxProfit);
    }

    static int LCBB(){
        Queue<Node> pq=new PriorityQueue<>(Comparator.comparingDouble(n -> n.lowerBound));
        Node root=new Node();
        root.level=0;
        root.profit=0;
        root.weight=0;

        root.upperBound= -calculateUpperBound(root, capacity);
        root.lowerBound= -calculateLowerBound(root, capacity);

        pq.add(root);

        double bestCost = root.lowerBound;
        int bestProfit=0;

        while(!pq.isEmpty()){
            Node node=pq.poll();
            if(node.level ==n ) continue;

        Node left = new Node();
        left.level = node.level+1;
        left.weight=node.weight + items[node.level].weight;
        left.profit=node.profit + items[node.level].profit;

        if(left.weight <= capacity){
            left.upperBound = -calculateUpperBound(left, capacity);
                left.lowerBound = -calculateLowerBound(left, capacity);

                if (left.lowerBound < bestCost)
                    pq.add(left);

                // Update best profit if better
                if (left.profit > bestProfit)
                    bestProfit = left.profit;
        }
        // Right child: exclude the next item
            Node right = new Node();
            right.level = node.level + 1;
            right.weight = node.weight;
            right.profit = node.profit;
            right.upperBound = -calculateUpperBound(right, capacity);
            right.lowerBound = -calculateLowerBound(right, capacity);

            if (right.lowerBound < bestCost)
                pq.add(right);
    }
             return bestProfit;
        }
    

    static double calculateUpperBound(Node node,int capacity){
        int weight=node.weight;
        double bound = node.profit;
        int j=node.level;
        while(j<n && weight+items[j].weight <= capacity){
            weight+=items[j].weight;
            bound+=items[j].profit;
            j++;
        }
        return bound;
    }

    static double calculateLowerBound(Node node, int capacity){
        int weight=node.weight;
        double bound=node.profit;
        int j=node.level;

        while(j<n && weight+items[j].weight <= capacity ){
            weight += items[j].weight;
            bound += items[j].profit;
            j++;
        }
        if(j<n){
            int remaining = capacity -weight;
            bound += items[j].ratio*remaining;
        }
        return bound;
    }
}
