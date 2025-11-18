import java.util.Scanner;

public class QuickSortAlgorithm {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //Take input for array size
        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        // size must be positive
        while (n <= 0) {
            System.out.println("Array size must be positive. Enter again");
            n=sc.nextInt();
        }

        int[] arr = new int[n];

        // Input array elements
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        //  Display original array
        System.out.println("Original Array:");
        printArray(arr);

        // Apply quick sort
        quickSort(arr, 0, arr.length - 1);

        //  Display sorted array
        System.out.println("\nSorted Array:");
        printArray(arr);
    }

    // Function to print array
    public static void printArray(int[] arr) {
        for (int val : arr) {
            System.out.print(val + " ");
        }
        System.out.println();
    }

    // QuickSort Function
    public static void quickSort(int[] A, int start, int end) {
        if (start < end) {
            int left = start;
            int right = end;
            int mid = (start + end) / 2;
            int pivot = A[mid]; // Pivot element

            // Partition step
            while (left <= right) {
                while (A[left] < pivot) {
                    left++;
                }
                while (A[right] > pivot) {
                    right--;
                }
                if (left <= right) {
                    int temp = A[left];
                    A[left] = A[right];
                    A[right] = temp;
                    left++;
                    right--;
                }
            }

            // Print current step after partition
            System.out.print("After partition (" + start + " to " + end + "): ");
            printArray(A);

            // Recursive calls
            quickSort(A, start, right);
            quickSort(A, left, end);
        }
    }
}
