// Find the middle node of a linked list in one pass using two pointers (slow and fast).

package LinkedList;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class FindMiddleNode {

    public static Node findMiddle(Node head){
        if(head==null){
            return null;
        }

        Node slow = head;
        Node fast = head;

        while(fast!=null && fast.next!=null){
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;

    }

    public static void main(String[] args) {
        Node head = null;

        head = LinkedListInsertion.insertAtEnd(head, 1);
        head = LinkedListInsertion.insertAtEnd(head, 2);
        head = LinkedListInsertion.insertAtEnd(head, 3);
        head = LinkedListInsertion.insertAtEnd(head, 4);
        head = LinkedListInsertion.insertAtEnd(head, 5);
        //head = LinkedListInsertion.insertAtEnd(head, 6);

        Node middleNode = findMiddle(head);
        if (middleNode != null) {
            System.out.println("Middle node data: " + middleNode.data);
        } else {
            System.out.println("The linked list is empty.");
        }
    }
    
}
