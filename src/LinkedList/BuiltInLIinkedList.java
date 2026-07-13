package LinkedList;

import java.util.LinkedList;
import java.util.Stack;

public class BuiltInLIinkedList {
    public static void main(String[] args) {
        LinkedList<Integer> ll = new LinkedList<>();
        ll.add(3);
        ll.add(8);
        ll.add(1);
        ll.add(2);
        ll.add(6);
        System.out.println(ll);
        ll.remove(3);
        System.out.println(ll);
        String str = "28239u2";
        System.out.println(str.length());
        System.out.println();

        Stack<Integer> st = new Stack<>();
        System.out.println(st);
    }
}
