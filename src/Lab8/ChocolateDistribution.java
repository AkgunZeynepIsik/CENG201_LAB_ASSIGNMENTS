package Lab8;

public class ChocolateDistribution {
    public static int[] value;

    // TODO 1: Implement Merge Sort.
    public static void mergeSort(int[] arr, int left, int right) {

        // Step 1: Check whether the subarray has more than one element.

        // Step 2: Find the middle index.

        // Step 3: Recursively sort the left half.

        // Step 4: Recursively sort the right half.

        // Step 5: Merge the two sorted halves.
    }

    // TODO 2: Merge two sorted subarrays.
    public static void merge(int[] arr, int left, int mid, int right) {

        // Step 1: Create temporary arrays for the left and right halves.

        // Step 2: Copy the elements into the temporary arrays.

        // Step 3: Initialize index variables for both arrays
        // and the original array.

        // Step 4: Compare elements and copy the smaller one
        // into the original array.

        // Step 5: Copy any remaining elements.
    }

    // TODO 3: Find the minimum difference.

    public static int[] findMinDifference(int[] arr, int m) {

        int n = arr.length;

        // Step 1: Check whether the number of students is valid.
        // If m <= 0 or m > n, return null.


        // Step 2: Sort the array using the mergeSort() method.


        // Step 3: Initialize the minimum difference.
        // Use Integer.MAX_VALUE.


        // Step 4: Create a variable to store the starting index
        // of the group that has the minimum difference.
        // Initialize it to 0.


        // Step 5: Examine every consecutive group of m packets.
        // Use a for loop from i = 0 to i <= n - m.


        // Step 6: Calculate the difference between the
        // last and first elements of the current group.


        // Step 7: If the calculated difference is smaller
        // than the current minimum difference:
        // - Update minDifference.
        // - Update the starting index of the selected group.


        // Step 8: Create a new integer array of size m
        // to store the selected packets.


        // Step 9: Copy the selected m packets from the sorted
        // array into the new array.



    return value;     // Step 10: Return the array containing the selected packets.
    }
}
