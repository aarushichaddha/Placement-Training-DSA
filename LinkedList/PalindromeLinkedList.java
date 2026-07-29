// Check if a linked list is a palindrome or not.

package LinkedList;

public class PalindromeLinkedList {
    public static boolean isPalindrome(Node head) {
        if (head == null || head.next == null) {
            return true; // An empty list or a single node is a palindrome
        }

        // Step 1: Find the middle of the linked list
        Node slow = head;
        Node fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // Step 2: Reverse the second half of the linked list
        Node secondHalfHead = reverseList(slow);

        // Step 3: Compare the first half and the reversed second half
        Node firstHalfHead = head;
        while (secondHalfHead != null) {
            if (firstHalfHead.data != secondHalfHead.data) {
                return false; // Not a palindrome
            }
            firstHalfHead = firstHalfHead.next;
            secondHalfHead = secondHalfHead.next;
        }

        return true; // It's a palindrome
    }

    private static Node reverseList(Node head) {
        Node prev = null;
        Node current = head;
        Node next = null;

        while (current != null) {
            next = current.next; // Store the next node
            current.next = prev; // Reverse the link
            prev = current;      // Move prev to current
            current = next;      // Move to the next node
        }

        return prev; // New head of the reversed list
    }

    public static void main(String[] args) {
        Node head = null;

        head = LinkedListInsertion.insertAtEnd(head, 1);
        head = LinkedListInsertion.insertAtEnd(head, 2);
        head = LinkedListInsertion.insertAtEnd(head, 3);
        head = LinkedListInsertion.insertAtEnd(head, 2);
        head = LinkedListInsertion.insertAtEnd(head, 1);

        if (isPalindrome(head)) {
            System.out.println("The linked list is a palindrome.");
        } else {
            System.out.println("The linked list is not a palindrome.");
        }
    }
}
