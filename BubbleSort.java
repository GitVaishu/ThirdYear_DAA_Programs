import java.util.Scanner;
import java.util.Arrays;

public class BubbleSort {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the total number of elements: ");
        int n = scanner.nextInt();

        if (n > 0) {
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) {
                System.out.print("Enter element " + (i + 1) + ": "); 
                arr[i] = scanner.nextInt();
            }

            System.out.println("\n--- Starting Bubble Sort ---\n");
            
            // Call the bubbleSort method
            bubbleSort(arr); 

            System.out.println("\n--- Final Sorted array ---");
            for (int num : arr) {
                System.out.print(num + " ");
            }
            System.out.println();
        } else {
            System.out.println("Invalid Input!");
        }
        scanner.close();
    }

    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        boolean swapped;
        
        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            
            // Inner loop compares adjacent elements
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    // Swap adjacent elements if they are in the wrong order
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }
            
            System.out.println("Array after Pass " + (i + 1) + ": " + Arrays.toString(arr));

            //  If no two elements were swapped, array is already sorted
            if (!swapped) {
                System.out.println("Optimization: Array is sorted. Breaking after Pass " + (i + 1));
                break;
            }
        }
    }
}
