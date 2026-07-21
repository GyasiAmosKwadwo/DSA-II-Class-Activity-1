/**
 * BinarySearchTree.java
 * DCIT 308 - Mini-Lab 2
 * BST implementation for searching requests by request ID.
 * Includes recursive inorder traversal (required recursion component).
 */
public class BinarySearchTree {
    private TreeNode root;
    private int size;

    private static class TreeNode {
        Request data;
        TreeNode left;
        TreeNode right;

        TreeNode(Request data) {
            this.data = data;
            this.left = this.right = null;
        }
    }

    public BinarySearchTree() {
        root = null;
        size = 0;
    }

    /**
     * Insert a request into the BST keyed by request ID.
     */
    public void insert(Request request) {
        root = insertRec(root, request);
        size++;
    }

    /**
     * RECURSIVE insert helper.
     */
    private TreeNode insertRec(TreeNode node, Request request) {
        if (node == null) {
            return new TreeNode(request);
        }

        if (request.getRequestId() < node.data.getRequestId()) {
            node.left = insertRec(node.left, request);
        } else if (request.getRequestId() > node.data.getRequestId()) {
            node.right = insertRec(node.right, request);
        } else {
            // Duplicate ID — just update the data
            node.data = request;
            size--;
        }
        return node;
    }

    /**
     * Search for a request by request ID.
     * @return the Request if found, null otherwise
     */
    public Request search(int requestId) {
        return searchRec(root, requestId, new StringBuilder());
    }

    /**
     * RECURSIVE search that also prints the path followed.
     * @param sb StringBuilder to accumulate the search path
     * @return the Request if found, null otherwise
     */
    private Request searchRec(TreeNode node, int requestId, StringBuilder path) {
        if (node == null) {
            path.append("NOT FOUND");
            return null;
        }

        path.append(node.data.getRequestId()).append(" → ");

        if (requestId == node.data.getRequestId()) {
            path.append("FOUND!");
            return node.data;
        } else if (requestId < node.data.getRequestId()) {
            return searchRec(node.left, requestId, path);
        } else {
            return searchRec(node.right, requestId, path);
        }
    }

    /**
     * Search with path output.
     * Returns int[] where [0] = requestId found (or -1), [1] is just a marker.
     * The path is returned via the StringBuilder parameter.
     */
    public String searchWithPath(int requestId) {
        StringBuilder path = new StringBuilder();
        Request result = searchRec(root, requestId, path);
        return "Search path: " + path.toString() +
               (result != null ? " → Found: " + result.toShortString()
                               : " → Request not found");
    }

    /**
     * RECURSIVE inorder traversal — returns requests sorted by request ID.
     */
    public java.util.List<Request> inorderTraversal() {
        java.util.List<Request> result = new java.util.ArrayList<>();
        inorderRec(root, result);
        return result;
    }

    /**
     * RECURSIVE inorder helper (Left → Root → Right).
     * This satisfies the recursion requirement for Mini-Lab 2.
     */
    private void inorderRec(TreeNode node, java.util.List<Request> result) {
        if (node == null) return;
        inorderRec(node.left, result);
        result.add(node.data);
        inorderRec(node.right, result);
    }

    /**
     * RECURSIVE preorder traversal (Root → Left → Right).
     */
    public java.util.List<Request> preorderTraversal() {
        java.util.List<Request> result = new java.util.ArrayList<>();
        preorderRec(root, result);
        return result;
    }

    private void preorderRec(TreeNode node, java.util.List<Request> result) {
        if (node == null) return;
        result.add(node.data);
        preorderRec(node.left, result);
        preorderRec(node.right, result);
    }

    /**
     * RECURSIVE postorder traversal (Left → Right → Root).
     */
    public java.util.List<Request> postorderTraversal() {
        java.util.List<Request> result = new java.util.ArrayList<>();
        postorderRec(root, result);
        return result;
    }

    private void postorderRec(TreeNode node, java.util.List<Request> result) {
        if (node == null) return;
        postorderRec(node.left, result);
        postorderRec(node.right, result);
        result.add(node.data);
    }

    /**
     * Check if the BST is empty.
     */
    public boolean isEmpty() {
        return root == null;
    }

    /**
     * Get size of BST.
     */
    public int size() {
        return size;
    }

    @Override
    public String toString() {
        java.util.List<Request> sorted = inorderTraversal();
        if (sorted.isEmpty()) return "[empty]";
        StringBuilder sb = new StringBuilder("BST (inorder): [");
        for (int i = 0; i < sorted.size(); i++) {
            sb.append(sorted.get(i).toShortString());
            if (i < sorted.size() - 1) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }
}

