
// Rotate a linked list to the right by k places.

package LinkedList;

public class RotateList {
    public static Node rotateRight(Node head, int k) {
        if (head == null || head.next == null || k <= 0) {
            return head;
        }

        // Compute the length of the linked list
        Node current = head;
        int length = 1; // Start with 1 to count the head
        while (current.next != null) {
            current = current.next;
            length++;
        }

        // Connect the last node to the head to make it circular
        current.next = head;

        // Find the new tail: (length - k % length - 1)th node
        // and the new head: (length - k % length)th node
        k = k % length;
        int stepsToNewHead = length - k;
        Node newTail = head;
        for (int i = 1; i < stepsToNewHead; i++) {
            newTail = newTail.next;
        }
        Node newHead = newTail.next;

        // Break the circle
        newTail.next = null;

        return newHead;
    }

    public static void printList(Node head) {
        Node current = head;
        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Node head = null;

        head = LinkedListInsertion.insertAtEnd(head, 1);
        head = LinkedListInsertion.insertAtEnd(head, 2);
        head = LinkedListInsertion.insertAtEnd(head, 3);
        head = LinkedListInsertion.insertAtEnd(head, 4);
        head = LinkedListInsertion.insertAtEnd(head, 5);

        System.out.println("Original linked list:");
        printList(head);

        int k = 2; // Number of rotations
        head = rotateRight(head, k);

        System.out.println("Linked list after rotating " + k + " times:");
        printList(head);
    }
    
}
