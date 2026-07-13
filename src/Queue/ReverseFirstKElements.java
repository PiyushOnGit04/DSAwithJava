package Queue;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

public class ReverseFirstKElements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Queue<Integer> q = new LinkedList<>();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        q.add(6);
        q.add(7);
        int n = q.size();
        Stack<Integer> st = new Stack<>();
        System.out.print("Enter value of k : ");
        int k = sc.nextInt();

        for(int i = 0; i<k; i++){
            st.push(q.remove());
        }
        for(int i = 0; i<k; i++){
            q.add(st.pop());
        }
        for(int i = 0; i<n-k; i++){
            q.add(q.remove());
        }
        System.out.println(q);
    }
}
