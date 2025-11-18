 import java.util.*;

public class Fractional_KnapSack {

    public static class Item {
        int value;
        int weight;
        double valuebyweight;

        Item(int value, int weight) {
            this.value = value;
            this.weight = weight;
            this.valuebyweight = (double) value / weight; // FIXED: use double division
        }
    }
    public static class Sort implements Comparator<Item> {
        @Override
        public int compare(Item o1, Item o2) {
            return Double.compare(o2.valuebyweight, o1.valuebyweight); // sort descending
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of items present: ");
        int n = sc.nextInt();

        while (n < 0) {
            System.out.println("Number of items cannot be negative.");
            System.out.print("Re-enter number of items: ");
            n = sc.nextInt();
        }

        if (n == 0) {
            System.out.println("No items present. Maximum profit = 0");
        } else {
            Item[] items = new Item[n];
            for (int i = 0; i < n; i++) {
                System.out.print("Enter " + (i + 1) + ") Item Profit: ");
                int profit = sc.nextInt();

                System.out.print("Enter " + (i + 1) + ") Item Weight: ");
                int wt = sc.nextInt();

                while (wt <= 0) {
                    System.out.println("Weight must be greater than zero.");
                    System.out.print("Re-enter weight: ");
                    wt = sc.nextInt();
                }

                items[i] = new Item(profit, wt);
                System.out.println();
            }

            System.out.print("Enter capacity of the bag: ");
            int capacity = sc.nextInt();

            while (capacity < 0) {
                System.out.println("Bag capacity cannot be negative.");
                System.out.print("Re-enter capacity: ");
                capacity = sc.nextInt();
            }

            if (capacity == 0) {
                System.out.println("Bag capacity is zero, so maximum profit = 0");
            } else {
                double max_value = maximum_profit(items, capacity);
                System.out.println();
                System.out.println("The maximum profit is: " + max_value);
            }
        }
        sc.close();
    }

    private static double maximum_profit(Item[] items, int capacity) {
        System.out.println("\nBefore Sorting (by profit/weight ratio):");
        print_table(items);
        Arrays.sort(items, new Sort());

        System.out.println("\nAfter Sorting (by profit/weight ratio):");
        print_table(items);

        double totalValue = 0.0;

        for (Item it : items) {
            if (it.weight <= capacity) {
                totalValue += it.value;
                capacity -= it.weight;
            } else {
    
                totalValue += it.valuebyweight * capacity;
                capacity = 0;
            }

            System.out.println("Current total profit: " + totalValue);
            if (capacity == 0) break;
        }
        return totalValue;
    }

    private static void print_table(Item[] items) {
        System.out.println("\nItem\tProfit\tWeight\tProfit/Weight");
        int i = 1;
        for (Item it : items) {
            System.out.printf("%d\t%d\t%d\t%.2f\n", i++, it.value, it.weight, it.valuebyweight);
        }
    }
}
