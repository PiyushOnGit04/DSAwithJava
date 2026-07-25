package BinarySearchTree;

import java.util.ArrayList;

import static BinaryTrees.ImplementationOfBinaryTree.inorder;

public class ImplementBST {

    static class Node{
        int val;
        Node left;
        Node right;

        Node(int val){
            this.val = val;
        }

        public Node insertNode(Node root, int val){
            if(root == null){
                return new Node(val);
            }

            if (val < root.val) {
                root.left = insertNode(root.left, val);
            } else {
                root.right = insertNode(root.right, val);
            }

            return root;
        }

        public int maxNode(Node root){
            Node temp = root;
            while(temp.right != null){
                temp = temp.right;
            }
            return temp.val;
        }

        public int minNode(Node root){
            Node temp = root;
            while(temp.left != null){
                temp = temp.left;
            }
            return temp.val;
        }

        public boolean search(Node root, int target){
            if(root == null) return false;
            if(root.val == target) return true;
            else if(root.val < target)
                return search(root.right, target);
            else
                return search(root.left, target);

        }

        public int kthSmallest(Node root, int k) {

            ArrayList<Integer> list = new ArrayList<>();
            list = inorder(root, list);
            return list.get(k);
        }

        public ArrayList<Integer> inorder(Node root, ArrayList<Integer> list){
            if(root == null) return list;

            inorder(root.left, list);
            list.add(root.val);
            inorder(root.right, list);
            return list;
        }
    }

    public static void main(String[] args) {
        Node root = new Node(7);
        root.insertNode(root, 6);
        root.insertNode(root, 1);
        root.insertNode(root,10);
        root.insertNode(root, 11);
        root.insertNode(root, 5);
        root.insertNode(root, -4);
        root.insertNode(root, 1);
        root.insertNode(root, -14);
        root.insertNode(root, 0);

        System.out.println("Max in BST : "+root.maxNode(root));
        System.out.println("Min in BST : "+root.minNode(root));

        System.out.println(root.search(root, 32));
        ArrayList<Integer> inord = new ArrayList<>();
        inord = root.inorder(root, inord);

        for (int i = 0; i < inord.size(); i++) {
            System.out.print(inord.get(1)+" ");
        }

    }
}
