import java.util.Scanner;

public class MergeSort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input array size
        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        
        while (n <= 0) {
            System.out.println("Array size must be positive.");
            n=sc.nextInt();
        }

        int[] arr = new int[n];

        //Input array elements
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        //Display original array
        System.out.print("Original Array: ");
        printArr(arr);

        // Apply merge sort
        mergeSort(arr, 0, arr.length - 1);

        //Display final sorted array
        System.out.println("\nSorted Array: ");
        printArr(arr);
    }

    private static void mergeSort(int[] arr, int start, int end) {
        if (start >= end) {
            return;
        }

        int mid = (start + end) / 2;

        // Divide phase
        mergeSort(arr, start, mid);
        mergeSort(arr, mid + 1, end);

        // Conquer (merge) phase
        merge(arr, start, mid, end);

        // Show current step
        System.out.print("After merging from index " + start + " to " + end + ": ");
        printArr(arr);
        System.out.println();
    }

    private static void merge(int[] arr, int start, int mid, int end) {
        int[] result = new int[end - start + 1];
        int i = start;
        int j = mid + 1;
        int k = 0;

        // Merge two sorted halves
        while (i <= mid && j <= end) {
            if (arr[i] <= arr[j]) {
                result[k++] = arr[i++];
            } else {
                result[k++] = arr[j++];
            }
        }

        // Copy remaining elements
        while (i <= mid) {
            result[k++] = arr[i++];
        }

        while (j <= end) {
            result[k++] = arr[j++];
        }

        // Copy merged elements back to original array
        for (int x = 0; x < result.length; x++) {
            arr[start + x] = result[x];
        }
    }

    private static void printArr(int[] arr) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}
