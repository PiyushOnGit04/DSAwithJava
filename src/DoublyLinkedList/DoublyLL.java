package DoublyLinkedList;
class Node{
    int val;
    Node next;
    Node prev;

    Node(int val){
        this.val = val;
    }

    Node(int val, Node prev){
        this.val = val;
        this.prev = prev;
    }

    Node(int val, Node prev, Node next){
        this.val = val;
        this.next = next;
        this.prev = prev;
    }
}
class DoublyList{
    Node head;
    Node tail;
    int size;

    void display(){
        Node temp = head;
        while(temp != null){
            System.out.print(temp.val+" ");
            temp = temp.next;
        }
        System.out.println();
    }

    void displayReverse(){
        Node temp = tail;
        while(temp != null){
            System.out.print(temp.val+" ");
            temp = temp.prev;
        }
        System.out.println();
    }

    void size(){
        System.out.println("Size : "+size);
    }

    void addAtHead(int val){
        Node temp = new Node(val);
        if(head == null && tail == null){

            head = temp;
            tail = temp;
        }
        else{
            temp.next = head;
            head.prev = temp;
            head = temp;
        }
        size++;
    }

    void addAtTail(int val){
        Node temp = new Node(val);

        if (head == null) {
            head = temp;
            tail = temp;
        } else {
            tail.next = temp;
            temp.prev = tail;
            tail = temp;
        }

        size++;
    }

    void deleteAtHead(){
        if (head == null || head.next == null) {
             head = tail = null;
        }
        else{
            head = head.next;
            head.prev = null;
        }
        size--;
    }

    void deleteAtTail(){
        if (head == null || head.next == null) {
            head = tail = null;
        }
        else{
            tail = tail.prev;
            tail.next = null;
        }
        size--;
    }

    void insertAt(int idx, int val){
        Node c = new Node(val);

        Node f = head;
        Node b = head;
        int temp = 1;
        if(idx==0) {
            addAtHead(val);
        }
        else{
            while(temp != idx){ 
                f = f.next;
                f.prev = b;
                temp ++;
            }
        }
    }
}
public class DoublyLL {
    public static void main(String[] args) {
        DoublyList list = new DoublyList();
        list.addAtHead(4);
        list.addAtHead(5);
        list.addAtHead(9);
        list.addAtTail(7);
        list.addAtTail(1);
//        list.deleteAtHead();
        list.deleteAtTail();
        list.display();
        list.displayReverse();
        list.size();
    }
}
