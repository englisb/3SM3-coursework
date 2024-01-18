package lab1;

import java.util.ArrayList;

public class BinTree {
    private TNode root;

    public BinTree(String[] a) {
        //Each String in the array a is a binary sequence (contains only 0’s and 1’s) representing a codeword. The codeword stored in a[i] corresponds to the alphabet symbol ci
        root.data = null;               //pitfall prevention: is this a level order binary tree [check topic 3 notes for definition](full/proper binary tree according to chat) 
                                        //representation that uses 'X' at a[i]? should be, to make the '2*i' stuff simpler. Let's assume so
        root.left = TNode(a[2 * i], TNode(),);
        root.right = TNode(a[2 * i + 1],,);
            
    }                                

    public ArrayList<String> decode(String s) {
        // your decode method code here
    }

    public void printTree() {
        printTree(root);
    }

    public void optimize() {
        // your optimize method code here
    }

    public ArrayList<String> getCodewords() {
        // your getCodewords method code here
    }

    public String[] toArray() {
        // your toArray method code here
    }

    public String encode(ArrayList<String> a) {
        // your encode method code here
    }

    public String toString() {
        // your toString method code here
        return "";
    }

    private TNode BinTree(String[] a, int i){
        if (i == a.length()) {
            return;
        }
            return TNode(a[i], BinTree(a, 2 * i), BinTree(a, 2 * i + 1));
    }

    private void printTree(TNode t) {
        // your printTree method code here
        if (t != null) {
            printTree(t.left);
            if (t.data == null)
                System.out.print("I ");
            else
                System.out.print(t.data + " ");
            printTree(t.right);
        }
    }
}
