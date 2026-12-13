public class LinkedListOperations {

    static class Node {
        int data;
        Node next;
        Node(int data) { this.data = data; }
    }

    // Reverse a Singly Linked List - O(n) time, O(1) space
    public static Node reverseList(Node head) {
        Node prev = null, curr = head;
        while (curr != null) {
            Node nextTemp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = nextTemp;
        }
        return prev;
    }

    // Detect Cycle using Floyd's Tortoise and Hare Algorithm - O(n) time, O(1) space
    public static boolean hasCycle(Node head) {
        Node slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) return true;
        }
        return false;
    }

    public static void main(String[] args) {
        Node head = new Node(10);
        head.next = new Node(20);
        head.next.next = new Node(30);

        System.out.println("Has Cycle: " + hasCycle(head));
        head = reverseList(head);
        System.out.println("New Head after Reverse: " + head.data);
    }
}
