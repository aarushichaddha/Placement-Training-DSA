//reverse a linked list.


package LinkedList;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class ReverseLinkedList {
    public static Node reverseList(Node head) {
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

        head = reverseList(head);

        System.out.println("Reversed linked list:");
        printList(head);
    }
}
