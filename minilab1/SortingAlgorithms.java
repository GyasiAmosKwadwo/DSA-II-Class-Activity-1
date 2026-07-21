/**
 * SortingAlgorithms.java
 * DCIT 308 - Mini-Lab 1
 * Implements Selection Sort (on score), Insertion Sort (on score), and Merge Sort (on indexNumber).
 * Each method counts the number of comparisons made.
 */

public class SortingAlgorithms {

    // ============================================================
    // PSEUDOCODE: SELECTION_SORT(A, n)
    // for i ← 0 to n-2
    //     minIdx ← i
    //     for j ← i+1 to n-1
    //         if A[j].score < A[minIdx].score
    //             minIdx ← j
    //     swap A[i] and A[minIdx]
    // ============================================================
    
    /**
     * Selection Sort — sorts by score (ascending).
     * @param arr array of StudentRecord
     * @return number of comparisons performed
     */
    public static int selectionSort(StudentRecord[] arr) {
        int n = arr.length;
        int comparisons = 0;

        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                comparisons++; // count each comparison
                if (arr[j].getScore() < arr[minIdx].getScore()) {
                    minIdx = j;
                }
            }
            // Swap arr[i] and arr[minIdx]
            StudentRecord temp = arr[i];
            arr[i] = arr[minIdx];
            arr[minIdx] = temp;
        }
        return comparisons;
    }


    // ============================================================
    // PSEUDOCODE: INSERTION_SORT(A, n)
    // for i ← 1 to n-1
    //     key ← A[i]
    //     j ← i-1
    //     while j ≥ 0 and A[j].score > key.score
    //         A[j+1] ← A[j]
    //         j ← j-1
    //     A[j+1] ← key
    // ============================================================
    
    /**
     * Insertion Sort — sorts by score (ascending).
     * @param arr array of StudentRecord
     * @return number of comparisons performed
     */
    public static int insertionSort(StudentRecord[] arr) {
        int n = arr.length;
        int comparisons = 0;

        for (int i = 1; i < n; i++) {
            StudentRecord key = arr[i];
            int j = i - 1;

            while (j >= 0) {
                comparisons++; // count comparison
                if (arr[j].getScore() > key.getScore()) {
                    arr[j + 1] = arr[j];
                    j--;
                } else {
                    break;
                }
            }
            arr[j + 1] = key;
        }
        return comparisons;
    }


    // ============================================================
    // PSEUDOCODE: MERGE_SORT(A)
    // if length(A) ≤ 1 then return A
    // split A into left and right
    // left ← MERGE_SORT(left)
    // right ← MERGE_SORT(right)
    // return MERGE(left, right)
    // ============================================================

    /**
     * Merge Sort — sorts by indexNumber (ascending).
     * @param arr array of StudentRecord
     * @param left left index (inclusive)
     * @param right right index (inclusive)
     * @return int[] where [0] = comparisons
     */
    public static int mergeSort(StudentRecord[] arr, int left, int right) {
        return mergeSortHelper(arr, left, right, new int[1]);
    }

    private static int mergeSortHelper(StudentRecord[] arr, int left, int right, int[] counter) {
        if (left < right) {
            int mid = left + (right - left) / 2;

            // Divide
            mergeSortHelper(arr, left, mid, counter);
            mergeSortHelper(arr, mid + 1, right, counter);

            // Conquer (merge)
            merge(arr, left, mid, right, counter);
        }
        return counter[0];
    }

    /**
     * Merge two sorted subarrays.
     */
    private static void merge(StudentRecord[] arr, int left, int mid, int right, int[] counter) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        // Create temp arrays
        StudentRecord[] leftArr = new StudentRecord[n1];
        StudentRecord[] rightArr = new StudentRecord[n2];

        for (int i = 0; i < n1; i++) leftArr[i] = arr[left + i];
        for (int j = 0; j < n2; j++) rightArr[j] = arr[mid + 1 + j];

        // Merge
        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) {
            counter[0]++; // count comparison
            if (leftArr[i].getIndexNumber() <= rightArr[j].getIndexNumber()) {
                arr[k] = leftArr[i];
                i++;
            } else {
                arr[k] = rightArr[j];
                j++;
            }
            k++;
        }

        // Copy remaining elements
        while (i < n1) {
            arr[k] = leftArr[i];
            i++;
            k++;
        }
        while (j < n2) {
            arr[k] = rightArr[j];
            j++;
            k++;
        }
    }

    /**
     * Convenience wrapper for Merge Sort that resets the counter.
     */
    public static int mergeSort(StudentRecord[] arr) {
        return mergeSort(arr, 0, arr.length - 1);
    }
}

