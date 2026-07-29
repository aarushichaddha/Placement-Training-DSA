// Reorder a linked list in the following pattern: L0 → Ln → L1 → Ln-1 → L2 → Ln-2 → …

package LinkedList;

public class ReorderList {

    public static void reorderList(Node head) {
        if (head == null || head.next == null) {
            return;
        }

        // Step 1: Find the middle of the linked list
        Node slow = head;
        Node fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // Step 2: Reverse the second half of the linked list
        Node prev = null;
        Node current = slow;
        while (current != null) {
            Node nextNode = current.next;
            current.next = prev;
            prev = current;
            current = nextNode;
        }

        // Step 3: Merge the two halves
        Node first = head;
        Node second = prev; // This is the head of the reversed second half
        while (second != null && first != null) {
            Node temp1 = first.next;
            Node temp2 = second.next;

            first.next = second;
            second.next = temp1;

            first = temp1;
            second = temp2;
        }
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

        reorderList(head);

        System.out.println("Reordered linked list:");
        printList(head);
    }
    
}
