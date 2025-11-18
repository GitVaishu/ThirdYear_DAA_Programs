import java.util.Scanner;

public class LinearSearch {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number of elements in the array: ");
        int n = scanner.nextInt();
        if (n > 0) {
            int[] arr = new int[n];
            System.out.println("Enter " + n + " elements:");
            for (int i = 0; i < n; i++) {
                arr[i] = scanner.nextInt();
            }
            System.out.print("Enter the target element to search for: ");
            int target = scanner.nextInt();
            // Recursive Method
            int recursiveResult = recursiveSearch(0, n, arr, target);
            if (recursiveResult == -1)
                System.out.println("Recursive: Element not found.");
            else
                System.out.println("Recursive: Element found at index " + recursiveResult);
            // Non-Recursive Method
            int nonRecursiveResult = nonRecursiveSearch(arr, target);
            if (nonRecursiveResult == -1)
                System.out.println("Non-Recursive: Element not found.");
            else
                System.out.println("Non-Recursive: Element found at index " +
                        nonRecursiveResult);
        } else {
            System.out.println("Invalid Input: Array size must be greater than 0.");
        }
        scanner.close();
    }

    // Recursive Method
    public static int recursiveSearch(int i, int n, int[] arr, int target) {
        if (i >= n)
            return -1; // Base case: Reached end of array
        if (arr[i] == target)
            return i; // Base case: Element found
        return recursiveSearch(i + 1, n, arr, target); // Recursive call
    }

    // Non-Recursive Method
    public static int nonRecursiveSearch(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i; // Return index if element is found
            }
        }
        return -1; // Element not found
    }
}
