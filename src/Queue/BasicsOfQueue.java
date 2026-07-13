package Queue;

import java.util.ArrayDeque;
import java.util.LinkedList;
import java.util.Queue;
import java.util.*;
public class BasicsOfQueue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // USING LINKED LIST
        Queue<Integer> qu = new LinkedList<>();
        qu.add(10);
        qu.add(20);
        qu.add(30);

        System.out.println(qu);

        //USING ARRAY DEQUE
        Queue<Integer> q = new ArrayDeque<>();
        q.add(11);
        q.add(22);
        q.add(33);
        q.add(44);
        q.add(55);
        q.add(66);

        System.out.println();


        int length = q.size();
        System.out.println(length);


        // insert at any position

        System.out.print("Enter index : ");
        int pos = sc.nextInt();
        System.out.print("Enter number : ");
        int num = sc.nextInt();
        for(int j = 0; j < pos; j++){
            q.add(q.remove());
        }
        q.add(num);
        for(int j = 0; j < length-pos; j++){
            q.add(q.remove());
        }
        System.out.println("After adding : "+q);


        //remove from any position

        for(int k = 0; k < pos; k++){
            q.add(q.remove());
        }
        q.remove();
        for(int k = 0; k < length-pos; k++){
            q.add(q.remove());
        }
        System.out.println("After removing : "+q);

    }
}
