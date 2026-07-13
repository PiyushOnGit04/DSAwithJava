package BinaryTrees;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class ImplementationOfBinaryTree {
    static class Node{
        int val;
        Node right;
        Node left;
        Node(int val){
            this.val = val;
        }
    }
    public static int size(Node root){
        if(root == null) return 0;
        return 1+size(root.left)+size(root.right);
    }
    public static void display(Node root){
        if(root == null) return;
        System.out.print(root.val+" ");
        display(root.left);
        display(root.right);
    }

    //////////////    BASIC OPERATIONS ON TREE   /////////////////////////


    public static int sumOfTree(Node root){
        if(root == null) return 0;
        return root.val + sumOfTree(root.left)+sumOfTree(root.right);
    }
    public static int maxInTree(Node root){
        if(root == null) return Integer.MIN_VALUE;
        return Math.max(root.val, Math.max(maxInTree(root.right), maxInTree(root.left)));
    }
    public static int levels(Node root){
        if(root == null) return 0;
        return 1+Math.max(levels(root.left),levels(root.right));
    }

    ////////////////  DFS TRAVERSALS   ////////////////////////////////////

    // PREORDER TRAVERSAL
    public static void preorder(Node root){
        if(root == null) return;
        System.out.print(root.val+" ");
        preorder(root.left);
        preorder(root.right);
    }
    public static void inorder(Node root){
        if(root == null) return;
        inorder(root.left);
        System.out.print(root.val+" ");
        inorder(root.right);
    }
    public static void postorder(Node root){
        if(root == null) return;

        postorder(root.left);
        postorder(root.right);
        System.out.print(root.val+" ");
    }

    ///////////////  BFS TRAVERSALS  /////////////////
    public static List<Integer> bfsTraversal(Node root){
        Queue<Node> q = new ArrayDeque<>();
        ArrayList<Integer> ans = new ArrayList<>();
        q.add(root);
        while(!q.isEmpty()){
            Node current = q.remove();
                if(current.left != null) q.add(current.left);
                if(current.right != null) q.add(current.right);
            System.out.print(current.val+" ");
            ans.add(current.val);
        }
        return ans;
    }

    ///// Check if the node exists
    public static boolean nodeExist(Node root, int target){
        if(root == null) return false;
        if(root.val == target) return true;
        return nodeExist(root.left, target) || nodeExist(root.right, target);
    }

    public static void main(String[] args) {
        // making nodes
        Node a = new Node(3);
        Node b = new Node(-1);
        Node c = new Node(1);
        Node d = new Node(4);
        Node e = new Node(2);
        Node f = new Node(9);
        Node g = new Node(5);

        // making tree by connecting the Nodes
        a.left = b; a.right = c;
        b.left = d; b.right = e;
        c.left = f; c.right = g;

        System.out.println(size(a));
        display(a);
        System.out.println();
        System.out.println("sum of tree nodes : "+sumOfTree(a));
        System.out.println("Max element in tree : "+maxInTree(a));
        System.out.println("Tree levels : "+levels(a));

        ///// TRAVERSING /////
        preorder(a);
        System.out.println();
        inorder(a);
        System.out.println(     );
        postorder(a);
        System.out.println();

        System.out.println("bfs order : "+bfsTraversal(a));

        System.out.println(nodeExist(a, 23));
    }
}
