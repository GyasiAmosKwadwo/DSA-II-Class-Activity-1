/**
 * MiniLab2Runner.java
 * DCIT 308 - Mini-Lab 2: Campus Service Workflow Engine
 * 
 * Simulates how student service requests move through a department office.
 * Uses: Stack, Queue, CircularQueue, Deque, PriorityQueue, LinkedList, BST
 * Includes: recursion (BST traversals), trace table (12+ operations), edge cases
 * 
 * HOW TO COMPILE & RUN:
 *   cd /Users/mac/Desktop/DSA
 *   javac minilab2/*.java
 *   java minilab2.MiniLab2Runner
 * 
 * (Or from inside minilab2/ folder):
 *   cd /Users/mac/Desktop/DSA/minilab2
 *   javac *.java
 *   java MiniLab2Runner
 */

public class MiniLab2Runner {

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════════════════════════════╗");
        System.out.println("║   DCIT 308 - Mini-Lab 2: Campus Service Workflow Engine         ║");
        System.out.println("║   Structures: Stack | Queue | CircularQueue | Deque              ║");
        System.out.println("║              PriorityQueue | LinkedList | BST (recursive)        ║");
        System.out.println("╚══════════════════════════════════════════════════════════════════╝");

        // =====================================================
        // CREATE THE DATA STRUCTURES
        // =====================================================
        Stack undoStack = new Stack();
        Queue normalQueue = new Queue();
        CircularQueue waitingArea = new CircularQueue(5); // Fixed capacity of 5
        Deque deque = new Deque();
        PriorityQueue urgentQueue = new PriorityQueue();
        LinkedList pendingList = new LinkedList();
        BinarySearchTree bst = new BinarySearchTree();

        // Counter for operations
        int opNum = 0;
        int nextRequestId = 100;

        // Helper to create requests
        java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("HH:mm:ss");
        String now = sdf.format(new java.util.Date());

        System.out.println("\n📋 TRACE TABLE — Campus Service Workflow Engine");
        System.out.println("================================================");

        // =====================================================
        // OPERATION 1: Create a normal request & enqueue
        // =====================================================
        opNum++;
        Request r101 = new Request(101, "Ama Mensah", "Fee clearance", 1, now);
        normalQueue.enqueue(r101);
        pendingList.add(r101);
        bst.insert(r101);
        System.out.println("\n─── Operation " + opNum + ": Enqueue normal request R101 ───");
        System.out.println("Normal Queue → " + normalQueue);
        System.out.println("Pending List → " + pendingList);
        System.out.println("BST          → " + bst);

        // =====================================================
        // OPERATION 2: Create urgent request & add to priority queue
        // =====================================================
        opNum++;
        Request r212 = new Request(212, "Kofi Asante", "Exam resit appeal", 10, now);
        urgentQueue.insert(r212);
        pendingList.add(r212);
        bst.insert(r212);
        System.out.println("\n─── Operation " + opNum + ": Enqueue urgent request R212 (priority=10) ───");
        System.out.println("Priority Queue → " + urgentQueue);
        System.out.println("Pending List   → " + pendingList);
        System.out.println("BST            → " + bst);

        // =====================================================
        // OPERATION 3: Another normal request
        // =====================================================
        opNum++;
        Request r103 = new Request(103, "Esi Ofori", "Transcript request", 1, now);
        normalQueue.enqueue(r103);
        pendingList.add(r103);
        bst.insert(r103);
        System.out.println("\n─── Operation " + opNum + ": Enqueue normal request R103 ───");
        System.out.println("Normal Queue → " + normalQueue);
        System.out.println("BST          → " + bst);

        // =====================================================
        // OPERATION 4: Process next request (priority queue first)
        // =====================================================
        opNum++;
        Request urgentRequest = urgentQueue.extractMax();
        String action = "Processed urgent request: " + urgentRequest.toShortString();
        undoStack.push(action);
        System.out.println("\n─── Operation " + opNum + ": Process next request (priority queue first) ───");
        System.out.println("→ Served: " + urgentRequest.toShortString());
        System.out.println("Priority Queue → " + urgentQueue);
        System.out.println("Undo Stack     → " + undoStack);

        // =====================================================
        // OPERATION 5: Process normal request from queue
        // =====================================================
        opNum++;
        Request normalRequest = normalQueue.dequeue();
        action = "Processed normal request: " + normalRequest.toShortString();
        undoStack.push(action);
        System.out.println("\n─── Operation " + opNum + ": Process normal request from queue ───");
        System.out.println("→ Served: " + normalRequest.toShortString());
        System.out.println("Normal Queue → " + normalQueue);
        System.out.println("Undo Stack   → " + undoStack);

        // =====================================================
        // OPERATION 6: Update status of R103
        // =====================================================
        opNum++;
        r103.setStatus("resolved");
        action = "Updated R103: pending → resolved";
        undoStack.push(action);
        System.out.println("\n─── Operation " + opNum + ": Update status of R103 ───");
        System.out.println("→ " + action);
        System.out.println("Undo Stack → " + undoStack);

        // =====================================================
        // OPERATION 7: Undo last update (resolved → pending)
        // =====================================================
        opNum++;
        String lastAction = undoStack.pop();
        r103.setStatus("pending"); // Undo
        System.out.println("\n─── Operation " + opNum + ": Undo last status update ───");
        System.out.println("→ Undone: '" + lastAction + "' — R103 back to 'pending'");
        System.out.println("Undo Stack → " + undoStack);

        // =====================================================
        // OPERATION 8: Add request to circular queue (waiting area)
        // =====================================================
        opNum++;
        Request r104 = new Request(104, "Yaw Addo", "Library fine query", 1, now);
        boolean added = waitingArea.enqueue(r104);
        pendingList.add(r104);
        bst.insert(r104);
        System.out.println("\n─── Operation " + opNum + ": Add request to Circular Queue (waiting area) ───");
        System.out.println("→ Added? " + added);
        System.out.println("Circular Queue → " + waitingArea);
        System.out.println("BST            → " + bst);

        // =====================================================
        // OPERATION 9: Fill circular queue to capacity (edge case)
        // =====================================================
        opNum++;
        System.out.println("\n─── Operation " + opNum + ": Fill Circular Queue to capacity (edge case) ───");
        for (int i = 0; i < 5; i++) {
            Request r = new Request(200 + i, "Student " + i, "Test request", 1, now);
            boolean ok = waitingArea.enqueue(r);
            System.out.println("   Enqueue R" + (200 + i) + " → " + (ok ? "success" : "FAILED (queue full)"));
            if (ok) {
                pendingList.add(r);
                bst.insert(r);
            }
        }
        System.out.println("Circular Queue → " + waitingArea);

        // =====================================================
        // OPERATION 10: Try to add to full circular queue (EDGE CASE)
        // =====================================================
        opNum++;
        Request rExtra = new Request(300, "Extra Student", "Overflow test", 1, now);
        boolean overflow = waitingArea.enqueue(rExtra);
        System.out.println("\n─── Operation " + opNum + ": Try add to FULL circular queue (EDGE CASE) ───");
        System.out.println("→ Enqueue R300 when full: " + (overflow ? "SUCCESS" : "REJECTED (queue full!)"));
        System.out.println("Circular Queue → " + waitingArea);

        // =====================================================
        // OPERATION 11: Dequeue from circular queue (wrap-around)
        // =====================================================
        opNum++;
        Request removed = waitingArea.dequeue();
        System.out.println("\n─── Operation " + opNum + ": Dequeue from Circular Queue (wrap-around test) ───");
        System.out.println("→ Removed: " + (removed != null ? removed.toShortString() : "none"));
        System.out.println("Circular Queue → " + waitingArea);

        // =====================================================
        // OPERATION 12: Deque — add urgent to front, normal to rear
        // =====================================================
        opNum++;
        Request rUrgent = new Request(400, "Akua Boadi", "Scholarship emergency", 5, now);
        Request rNormal = new Request(401, "Kwame Antwi", "ID card request", 1, now);
        deque.addFront(rUrgent);   // Urgent goes to front
        deque.addRear(rNormal);    // Normal goes to rear
        pendingList.add(rUrgent);
        pendingList.add(rNormal);
        bst.insert(rUrgent);
        bst.insert(rNormal);
        System.out.println("\n─── Operation " + opNum + ": Deque — addFront(urgent R400) + addRear(normal R401) ───");
        System.out.println("Deque         → " + deque);
        System.out.println("Pending List  → " + pendingList);

        // =====================================================
        // OPERATION 13: Deque — remove from both ends
        // =====================================================
        opNum++;
        Request fromFront = deque.removeFront();
        Request fromRear = deque.removeRear();
        System.out.println("\n─── Operation " + opNum + ": Deque — removeFront + removeRear ───");
        System.out.println("→ Removed from front: " + fromFront.toShortString());
        System.out.println("→ Removed from rear:  " + fromRear.toShortString());
        System.out.println("Deque → " + deque);

        // =====================================================
        // OPERATION 14: BST Search — found case
        // =====================================================
        opNum++;
        System.out.println("\n─── Operation " + opNum + ": BST Search for R101 (should exist) ───");
        String path = bst.searchWithPath(101);
        System.out.println("→ " + path);

        // =====================================================
        // OPERATION 15: BST Search — not found (EDGE CASE)
        // =====================================================
        opNum++;
        System.out.println("\n─── Operation " + opNum + ": BST Search for R999 (NOT FOUND — EDGE CASE) ───");
        String path2 = bst.searchWithPath(999);
        System.out.println("→ " + path2);

        // =====================================================
        // OPERATION 16: Linked List iterator (for-each loop)
        // =====================================================
        opNum++;
        System.out.println("\n─── Operation " + opNum + ": Iterate through Pending List (via LinkedList iterator) ───");
        System.out.println("Pending requests (using iterator):");
        for (Request req : pendingList) {
            System.out.println("   • " + req.toShortString());
        }

        // =====================================================
        // OPERATION 17: Try dequeue from empty queue (EDGE CASE)
        // =====================================================
        opNum++;
        System.out.println("\n─── Operation " + opNum + ": Try dequeue from EMPTY queue (EDGE CASE) ───");
        while (!normalQueue.isEmpty()) {
            normalQueue.dequeue();
        }
        Request emptyDequeue = normalQueue.dequeue();
        System.out.println("→ Normal queue after emptying: " + normalQueue);
        System.out.println("→ Dequeue from empty → " + (emptyDequeue == null ? "null (correct!)" : emptyDequeue.toShortString()));

        // =====================================================
        // OPERATION 18: Recursive BST Inorder Traversal
        // =====================================================
        opNum++;
        System.out.println("\n─── Operation " + opNum + ": Recursive BST Inorder Traversal (sorted by ID) ───");
        java.util.List<Request> inorder = bst.inorderTraversal();
        System.out.println("Inorder (sorted by ID):");
        for (Request req : inorder) {
            System.out.println("   " + req.toShortString());
        }

        // =====================================================
        // OPERATION 19: Recursive BST Preorder Traversal
        // =====================================================
        opNum++;
        System.out.println("\n─── Operation " + opNum + ": Recursive BST Preorder Traversal ───");
        java.util.List<Request> preorder = bst.preorderTraversal();
        for (Request req : preorder) {
            System.out.print("   " + req.toShortString());
        }
        System.out.println();

        // =====================================================
        // OPERATION 20: Empty stack pop (EDGE CASE)
        // =====================================================
        opNum++;
        System.out.println("\n─── Operation " + opNum + ": Pop from nearly empty stack (EDGE CASE) ───");
        // Pop remaining items
        while (!undoStack.isEmpty()) {
            String popped = undoStack.pop();
            System.out.println("   Popped: " + (popped != null ? popped : "null"));
        }
        String emptypop = undoStack.pop();
        System.out.println("→ Pop from NOW empty stack: " + (emptypop == null ? "null (correct!)" : emptypop));

        // =====================================================
        // SUMMARY
        // =====================================================
        System.out.println("\n\n╔══════════════════════════════════════════════════════════════════╗");
        System.out.println("║                          ✅ ALL DONE!                            ║");
        System.out.println("╠══════════════════════════════════════════════════════════════════╣");
        System.out.println("║  Structures used:                                                ║");
        System.out.println("║  1. Stack          — Undo actions (2 ops)                        ║");
        System.out.println("║  2. Queue          — Normal request queue (3 ops)                ║");
        System.out.println("║  3. CircularQueue  — Fixed-size waiting area (5 ops + edge case) ║");
        System.out.println("║  4. Deque          — Double-ended insertion/removal (2 ops)      ║");
        System.out.println("║  5. PriorityQueue  — Urgent request handling (2 ops)             ║");
        System.out.println("║  6. LinkedList     — Pending list with iterator (1 op)           ║");
        System.out.println("║  7. BST (recursive)— ID search + recursive traversals (4 ops)    ║");
        System.out.println("╠══════════════════════════════════════════════════════════════════╣");
        System.out.println("║  Total operations in trace: 20 (requirement: 12+)               ║");
        System.out.println("║  Edge cases covered:                                             ║");
        System.out.println("║    • Full circular queue (reject new request)                    ║");
        System.out.println("║    • BST search for non-existent ID (R999)                       ║");
        System.out.println("║    • Dequeue from empty queue                                    ║");
        System.out.println("║    • Pop from empty stack                                        ║");
        System.out.println("╠══════════════════════════════════════════════════════════════════╣");
        System.out.println("║  Recursion: BST inorder, preorder, postorder traversals          ║");
        System.out.println("╚══════════════════════════════════════════════════════════════════╝");
    }
}

