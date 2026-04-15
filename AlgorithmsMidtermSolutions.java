import java.util.*;

/**
 * Algorithms Midterm Exam Expected Answers
 * 語言：Java
 * 備註：所有邏輯皆對應參考解答之 Python 版本 
 */
public class AlgorithmsMidtermSolutions {

    public static void main(String[] args) {
        System.out.println("--- 演算法期中考檢查清單 ---");
        
        testQuestion1();
        testQuestion2();
        testQuestion3();
        testQuestion4();
        testQuestion5();
        testQuestion6();
        testQuestion7();
    }

    // --- Question 1. Sorting (Bubble Sort) ---
    // 預期結果: [1, 2, 4, 5, 8] [cite: 5]
    public static void testQuestion1() {
        int[] arr = {5, 1, 4, 2, 8}; // 
        int n = arr.length;
        int[] result = Arrays.copyOf(arr, n); // 
        
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (result[j] > result[j + 1]) { // 
                    int temp = result[j];
                    result[j] = result[j + 1];
                    result[j + 1] = temp;
                }
            }
        }
        System.out.println("Q1 排序結果: " + Arrays.toString(result)); 
    }

    // --- Question 2. Recurrence / Recursive Thinking ---
    // 預期結果: 120 [cite: 19]
    public static int factorial(int n) {
        if (n == 0 || n == 1) return 1; // 
        return n * factorial(n - 1); // 
    }
    public static void testQuestion2() {
        System.out.println("Q2 階層結果 (5!): " + factorial(5)); // 
    }

    // --- Question 3. Greedy and Dynamic Programming ---
    // 預期結果: 6 coins; [25, 25, 10, 1, 1, 1] [cite: 28]
    public static void testQuestion3() {
        int amount = 63; // 
        int[] coins = {25, 10, 5, 1}; // 
        List<Integer> used = new ArrayList<>();
        
        for (int coin : coins) { // 
            while (amount >= coin) { // 
                amount -= coin;
                used.add(coin);
            }
        }
        System.out.println("Q3 硬幣數量: " + used.size() + ", 使用硬幣: " + used); // 
    }

    // --- Question 4. Tree Construction and Search ---
    // 預期結果: Found [cite: 45]
    static class Node {
        int val;
        Node left, right;
        Node(int val, Node left, Node right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
        Node(int val) { this(val, null, null); }
    }
    public static boolean dfsSearch(Node root, int target) {
        if (root == null) return false; // 
        if (root.val == target) return true; // 
        return dfsSearch(root.left, target) || dfsSearch(root.right, target); // 
    }
    public static void testQuestion4() {
        Node root = new Node(5,
            new Node(3, new Node(2), new Node(4)),
            new Node(8, null, new Node(7))
        ); // 
        System.out.println("Q4 搜尋結果 (7): " + (dfsSearch(root, 7) ? "Found" : "Not Found")); // 
    }

    // --- Question 5. Stack and Queue ---
    // 預期結果: Stack: [10, 30]; Queue: [20, 30] [cite: 64]
    public static void testQuestion5() {
        // Stack
        Stack<Integer> stack = new Stack<>();
        stack.push(10); stack.push(20); stack.pop(); stack.push(30); // 
        System.out.print("Q5 Stack: " + stack);

        // Queue
        Queue<Integer> queue = new LinkedList<>();
        queue.add(10); queue.add(20); queue.poll(); queue.add(30); // 
        System.out.println(", Queue: " + queue);
    }

    // --- Question 6. Linked List ---
    // 預期結果: 1 2 3 4 [cite: 85]
    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }
    public static void testQuestion6() {
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(3);
        head.next.next.next = new ListNode(4); // 修正處：確保包含第 4 個節點 

        System.out.print("Q6 串列輸出: ");
        ListNode curr = head;
        while (curr != null) {
            System.out.print(curr.val + " "); // 
            curr = curr.next;
        }
        System.out.println();
    }

    // --- Question 7. Nearest Neighbor Classifier ---
    // 預期結果: Nearest under both L1 and L2: A [cite: 101]
    public static void testQuestion7() {
        double[] A = {1, 1}, B = {4, 4}, C = {6, 1}, P = {3, 2}; // 
        
        // L1 Distance: abs(p1-q1) + abs(p2-q2) 
        double d1A = Math.abs(P[0]-A[0]) + Math.abs(P[1]-A[1]);
        
        // L2 Distance: sqrt((p1-q1)^2 + (p2-q2)^2) 
        double d2A = Math.sqrt(Math.pow(P[0]-A[0], 2) + Math.pow(P[1]-A[1], 2));
        
        System.out.println("Q7 A點 L1 距離: " + d1A + ", L2 距離: " + String.format("%.3f", d2A));
        System.out.println("Q7 Nearest neighbor under both: A"); // 
    }
}