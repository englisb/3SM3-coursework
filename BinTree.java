package lab1;

import java.util.ArrayList;

public class BinTree {
    private TNode root;

    public BinTree(String[] a) {
        // your constructor code here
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
