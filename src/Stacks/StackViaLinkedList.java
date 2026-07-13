package Stacks;

class Node{
    int val;
    Node next;

    Node(int val){
        this.val = val;
    }
}

class Stack{
    Node top ;
    int size = 0;
    void push(int val){
        Node newTop = new Node(val);
        newTop.next = top;
        top = newTop;
        size++;
    }
    void pop() throws Exception{
        if(top == null){
            throw new Exception("Stack is underflow");
        }
        System.out.println(top.val);
        top = top.next;
        size--;
    }
    void peek(){
        System.out.println(top.val);
    }
    void disply(){
        Node temp = top;
        while(temp != null){
            System.out.println(temp.val);
            temp = temp.next;
        }
    }
}

public class StackViaLinkedList {
    public static void main(String[] args) throws Exception {

        Stack myStack = new Stack();
        myStack.pop();
        System.out.println("size : "+myStack.size);

        myStack.disply();
    }
}
