import java.util.Arrays;
import java.util.Scanner;

public class BinarySearch {
    public static int binarySearch(int arr[], int target) {
        int left = 0, right = arr.length - 1;

        while (left <= right) {
            // Print current half array
            System.out.print("Current array: ");
            for (int i = left; i <= right; i++) {
                System.out.print(arr[i] + " ");
            }
            System.out.println();

            int mid = left + (right - left) / 2;

            // Check if element is found
            if (arr[mid] == target) {
                System.out.println("Element found at index: " + mid);
                return mid;
            }

            // If target is greater, ignore left half
            if (arr[mid] < target) {
                left = mid + 1;
            } 
            // If target is smaller, ignore right half
            else {
                right = mid - 1;
            }
        }

        System.out.println("Element not found.");
        return -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input array size
        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Array size must be positive.");
            return;
        }

        int arr[] = new int[n];

        // Input array elements
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Sort the array
        Arrays.sort(arr);
        System.out.println("Sorted Array: " + Arrays.toString(arr));

        // Input element to search
        System.out.print("Enter element to search: ");
        int target = sc.nextInt();

        // Perform binary search
        binarySearch(arr, target);
    }
}
