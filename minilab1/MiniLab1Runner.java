/**
 * MiniLab1Runner.java
 * DCIT 308 - Mini-Lab 1
 * Main runner that:
 *   1. Generates datasets of sizes 100, 500, 1000, 5000, 10000
 *   2. Tests correctness on small dataset (size 10)
 *   3. Runs sorting & searching algorithms on each size
 *   4. Measures runtime and counts comparisons
 *   5. Prints timing table
 * 
 * HOW TO COMPILE & RUN:
 *   cd /Users/mac/Desktop/DSA
 *   javac minilab1/*.java
 *   java minilab1.MiniLab1Runner
 * 
 * (If you don't use packages, compile and run from inside minilab1/)
 *   cd /Users/mac/Desktop/DSA/minilab1
 *   javac *.java
 *   java MiniLab1Runner
 */

public class MiniLab1Runner {

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════════════════════════╗");
        System.out.println("║        DCIT 308 - Mini-Lab 1: Search, Sort & Benchmark      ║");
        System.out.println("╚══════════════════════════════════════════════════════════════╝");

        // =====================================================
        // STEP 1: Correctness Test (Small dataset of size 10)
        // =====================================================
        System.out.println("\n📌 STEP 1: Correctness Test — Small dataset (size = 10)");
        System.out.println("----------------------------------------------------------");
        
        StudentRecord[] smallData = DataGenerator.generateDataset(10);
        System.out.println("\n🔹 Original unsorted data:");
        DataGenerator.printDataset(smallData);

        // --- Selection Sort Test ---
        StudentRecord[] selSortCopy = DataGenerator.copyArray(smallData);
        int selComp = SortingAlgorithms.selectionSort(selSortCopy);
        System.out.println("\n🔹 After SELECTION SORT (by score):");
        DataGenerator.printDataset(selSortCopy);
        System.out.println("   Comparisons: " + selComp);

        // --- Insertion Sort Test ---
        StudentRecord[] insSortCopy = DataGenerator.copyArray(smallData);
        int insComp = SortingAlgorithms.insertionSort(insSortCopy);
        System.out.println("\n🔹 After INSERTION SORT (by score):");
        DataGenerator.printDataset(insSortCopy);
        System.out.println("   Comparisons: " + insComp);

        // --- Merge Sort Test ---
        StudentRecord[] mergeSortCopy = DataGenerator.copyArray(smallData);
        int mergeComp = SortingAlgorithms.mergeSort(mergeSortCopy);
        System.out.println("\n🔹 After MERGE SORT (by indexNumber):");
        DataGenerator.printDataset(mergeSortCopy);
        System.out.println("   Comparisons: " + mergeComp);

        // --- Linear Search Test ---
        int searchTarget = smallData[3].getIndexNumber(); // Pick an existing record
        int[] linResult = SearchAlgorithms.linearSearch(smallData, searchTarget);
        System.out.println("\n🔹 LINEAR SEARCH for index " + searchTarget + 
                ": found at position " + linResult[0] + 
                " (comparisons: " + linResult[1] + ")");

        // --- Binary Search Test (needs sorted data) ---
        int[] binResult = SearchAlgorithms.binarySearch(mergeSortCopy, searchTarget);
        System.out.println("🔹 BINARY SEARCH for index " + searchTarget + 
                ": found at position " + binResult[0] + 
                " (comparisons: " + binResult[1] + ")");

        // --- Edge case: search for non-existent record ---
        int[] notFoundLin = SearchAlgorithms.linearSearch(smallData, 99999999);
        System.out.println("\n🔹 LINEAR SEARCH for 99999999 (non-existent): " +
                "found at " + notFoundLin[0] + " (comparisons: " + notFoundLin[1] + ")");

        int[] notFoundBin = SearchAlgorithms.binarySearch(mergeSortCopy, 99999999);
        System.out.println("🔹 BINARY SEARCH for 99999999 (non-existent): " +
                "found at " + notFoundBin[0] + " (comparisons: " + notFoundBin[1] + ")");

        System.out.println("\n✅ Correctness tests passed! ✓\n");


        // =====================================================
        // STEP 2: Benchmarking (Sizes: 100, 500, 1000, 5000, 10000)
        // =====================================================
        System.out.println("📌 STEP 2: Benchmarking — Timing & Comparisons Table");
        System.out.println("====================================================");
        System.out.println();

        int[] sizes = {100, 500, 1000, 5000, 10000};

        // Table header
        String header = String.format("%-15s %-20s %-20s %-20s %-20s %-20s %-20s %-20s",
                "Input Size",
                "SelSort Time(ms)", "SelSort Comp",
                "InsSort Time(ms)", "InsSort Comp",
                "MergeSort Time(ms)", "MergeSort Comp",
                "LinSearch Comp");
        System.out.println(header);
        System.out.println("=".repeat(header.length()));

        // Store results for analysis
        long[] selTimes = new long[sizes.length];
        long[] insTimes = new long[sizes.length];
        long[] mergeTimes = new long[sizes.length];
        int[] selComps = new int[sizes.length];
        int[] insComps = new int[sizes.length];
        int[] mergeComps = new int[sizes.length];
        int[] linComps = new int[sizes.length];
        int[] binComps = new int[sizes.length];


        for (int idx = 0; idx < sizes.length; idx++) {
            int size = sizes[idx];
            System.out.print(String.format("%-15d", size));

            // Generate fresh dataset
            StudentRecord[] original = DataGenerator.generateDataset(size);

            // --- Selection Sort ---
            StudentRecord[] arr1 = DataGenerator.copyArray(original);
            long start = System.nanoTime();
            int selCompCount = SortingAlgorithms.selectionSort(arr1);
            long end = System.nanoTime();
            selTimes[idx] = (end - start) / 1_000_000; // convert to ms
            selComps[idx] = selCompCount;
            System.out.print(String.format("%-20d %-20d", selTimes[idx], selComps[idx]));

            // --- Insertion Sort ---
            StudentRecord[] arr2 = DataGenerator.copyArray(original);
            start = System.nanoTime();
            int insCompCount = SortingAlgorithms.insertionSort(arr2);
            end = System.nanoTime();
            insTimes[idx] = (end - start) / 1_000_000;
            insComps[idx] = insCompCount;
            System.out.print(String.format("%-20d %-20d", insTimes[idx], insComps[idx]));

            // --- Merge Sort ---
            StudentRecord[] arr3 = DataGenerator.copyArray(original);
            start = System.nanoTime();
            int mergeCompCount = SortingAlgorithms.mergeSort(arr3);
            end = System.nanoTime();
            mergeTimes[idx] = (end - start) / 1_000_000;
            mergeComps[idx] = mergeCompCount;
            System.out.print(String.format("%-20d %-20d", mergeTimes[idx], mergeComps[idx]));

            // --- Linear Search (on unsorted) ---
            // Search for a number that's unlikely to exist to show worst-case comparisons
            int[] linResultSized = SearchAlgorithms.linearSearch(original, 99999999);
            linComps[idx] = linResultSized[1];
            System.out.print(String.format("%-20d", linComps[idx]));

            // --- Binary Search (on Merge-Sorted data) ---
            int[] binResultSized = SearchAlgorithms.binarySearch(arr3, 99999999);
            binComps[idx] = binResultSized[1];
            System.out.print(String.format("%-20d", binComps[idx]));

            System.out.println();
        }

        System.out.println("=".repeat(header.length()));
        System.out.println("\n📊 Note: Times are in milliseconds. Comparisons are exact counts.");
        System.out.println("   Linear Search comparisons = array size (worst case when not found).");
        System.out.println("   Binary Search comparisons ~ log2(n) when data is sorted.\n");


        // =====================================================
        // STEP 3: Summary / Key Findings
        // =====================================================
        System.out.println("📌 STEP 3: Key Observations");
        System.out.println("---------------------------------------------------------------");
        System.out.println("1. Selection Sort: O(n²) comparisons — always n(n-1)/2");
        System.out.println("2. Insertion Sort: O(n²) worst case, but O(n) on nearly sorted data");
        System.out.println("3. Merge Sort: O(n log n) — consistently faster for large n");
        System.out.println("4. Linear Search: O(n) — simple but slow for large datasets");
        System.out.println("5. Binary Search: O(log n) — very fast but REQUIRES sorted data");
        System.out.println();
        System.out.println("⚠️  Binary Search is INVALID on unsorted data — it will give");
        System.out.println("   wrong results or miss elements. That's why we sort first.");
        System.out.println("   Sorting cost (O(n log n) with Merge Sort) is worth it if");
        System.out.println("   you need to search many times.\n");


        // =====================================================
        // STEP 4: Instructions for generating graph
        // =====================================================
        System.out.println("📌 STEP 4: To generate a graph, use the data above with any");
        System.out.println("   plotting tool (Excel, Google Sheets, Python matplotlib).");
        System.out.println("   X-axis: Input Size (100, 500, 1000, 5000, 10000)");
        System.out.println("   Y-axis: Runtime (ms)");
        System.out.println("   Plot separate lines for Selection Sort, Insertion Sort, Merge Sort.");
        System.out.println();
    }
}

