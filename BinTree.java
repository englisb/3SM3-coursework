package lab1;

import java.util.ArrayList;

import org.w3c.dom.Node;

public class BinTree {
    private TNode root;

    public BinTree(String[] a) {
        //Each String in the array a is a binary sequence (contains only 0’s and 1’s) representing a codeword. The codeword stored in a[i] corresponds to the alphabet symbol ci
        //first check if the array is valid
        //can be brute forced by going through the array which is O(n^2)
        //can be done by sorting which is O(L*nlog(n)) where L is the length of the longest bitstring
        //best solution is doing it while building the tree O(L*n)
        //[0,00] for 00 you encounter a leaf
        //[00,0] for 0 you encounter an internal node
        
        
        
        root = new Node();               //pitfall prevention: is this a level order binary tree [check topic 3 notes for definition](full/proper binary tree according to chat) 
                                        //representation that uses 'X' at a[i]? should be, to make the '2*i' stuff simpler. Let's assume so
        TNode curr = root;
        for (String bString : a) {
            for (char c : bString.toCharArray()) {
                if (c == '0') {
                    if (curr.left == null) {
                        curr.left = new TNode();
                    }

                }
                else{
                    
                }
            }
        }
            
        /* a = ['0','10','110','111']

        foreach code in a
            foreach j in code.length
                if 0
                    create node
		*/
		
	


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
        if (i == a.length) {
            return null;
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
