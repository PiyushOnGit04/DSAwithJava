package LinkedList;

class Node {
    int val;
    Node next;

    Node(int val) {
        this.val = val;
    }
}

class Linkedlist {
    static Node head;  // Initially null
    static Node tail;  // Initially null
    static int size = 0;

    // Insert at the end of the list
    public static void insertAtEnd(int val) {
        Node temp = new Node(val);
        if (head == null) {
            head = tail = temp;
        } else {
            tail.next = temp;
            tail = temp;
        }
        size++;
    }

    // Insert at the start of the list
    public static void insertAtStart(int val) {
        Node temp = new Node(val);
        temp.next = head;
        head = temp;
        if (tail == null) tail = temp;  // Handle empty list case
        size++;
    }

    //Insert at any index
    public static void insertAtIndex(int val, int idx){
        if(idx==0){
            insertAtStart(val);
            return;
        }
        Node temp = new Node(val);
        Node num = head;
        for(int i = 0; i<idx ; i++){
            num = num.next;
        }
        temp.next = num.next;
        num.next = temp;

    }

    // Delete from the start of the list
    public static void deleteFromStart() {
        if (head == null) {
            System.out.println("List is empty");
        } else {
            head = head.next;
            if (head == null) tail = null;  // Handle list becoming empty
        }
        size--;
    }
    // Delete any index node
    public static void deleteIdx(int idx){
        Node temp = head;
        for(int i = 0; i<idx; i++){
            temp = temp.next;
        }
        temp.next = temp.next.next;
    }

    public static int search(int val){
        int idx = 0;
        boolean exists = false;
        Node temp = head;
        while(temp != null){
            if(temp.val == val){
                exists = true;
                return idx;
            }
            temp = temp.next;
            idx++;
        }
        return -1;
    }
    // Display the list
    public static void display() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.val + " ");
            temp = temp.next;
        }
        System.out.println();
        System.out.println("List size : "+size);
    }

    public static void KthFromEnd(int k){
        Node temp = head;
        for(int i = 1; i<size-k+1; i++){
            temp = temp.next;
        }
        System.out.println(temp.val);
    }
}

public class LinkedListOperations {
    public static void main(String[] args) {
        Linkedlist ll = new Linkedlist();

        ll.insertAtStart(32);
        ll.insertAtEnd(53);
        ll.insertAtEnd(15);
        ll.insertAtEnd(86);
        ll.insertAtEnd(19);

        ll.display();

//        System.out.println(ll.search(8));
        ll.insertAtIndex(13, 2);
        ll.display();
        ll.deleteIdx(0);
        System.out.println();
        ll.display();
        ll.KthFromEnd(1);  // Kth Node from end
    }
}