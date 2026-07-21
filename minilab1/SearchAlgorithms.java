/**
 * SearchAlgorithms.java
 * DCIT 308 - Mini-Lab 1
 * Implements Linear Search (on unsorted data) and Binary Search (on data sorted by indexNumber).
 * Each method counts the number of comparisons made.
 */

public class SearchAlgorithms {

    // ============================================================
    // PSEUDOCODE: LINEAR_SEARCH(A, target)
    // for i ← 0 to length(A)-1
    //     if A[i].index == target
    //         return i
    // return NOT_FOUND
    // ============================================================

    /**
     * Linear Search — searches for indexNumber in unsorted array.
     * @param arr array of StudentRecord (unsorted)
     * @param targetIndex the indexNumber to find
     * @return int[] where [0] = position (or -1 if not found), [1] = comparisons
     */
    public static int[] linearSearch(StudentRecord[] arr, int targetIndex) {
        int comparisons = 0;

        for (int i = 0; i < arr.length; i++) {
            comparisons++;
            if (arr[i].getIndexNumber() == targetIndex) {
                return new int[]{i, comparisons}; // found
            }
        }
        return new int[]{-1, comparisons}; // not found
    }


    // ============================================================
    // PSEUDOCODE: BINARY_SEARCH(A, target)
    // low ← 0
    // high ← length(A)-1
    // while low ≤ high
    //     mid ← (low + high) // 2
    //     if A[mid].index == target
    //         then return mid
    //     else if target < A[mid].index
    //         then high ← mid - 1
    //     else low ← mid + 1
    // return NOT_FOUND
    // ============================================================

    /**
     * Binary Search — searches for indexNumber in array sorted by indexNumber.
     * Precondition: arr must be sorted by indexNumber in ascending order.
     * @param arr array of StudentRecord (sorted by indexNumber)
     * @param targetIndex the indexNumber to find
     * @return int[] where [0] = position (or -1 if not found), [1] = comparisons
     */
    public static int[] binarySearch(StudentRecord[] arr, int targetIndex) {
        int low = 0;
        int high = arr.length - 1;
        int comparisons = 0;

        while (low <= high) {
            comparisons++;
            int mid = low + (high - low) / 2;

            if (arr[mid].getIndexNumber() == targetIndex) {
                return new int[]{mid, comparisons}; // found
            } else if (targetIndex < arr[mid].getIndexNumber()) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return new int[]{-1, comparisons}; // not found
    }
}

