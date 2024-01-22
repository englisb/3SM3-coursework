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
        
        for (String bString : a){
            try {
                int (bString)
            } catch (Exception e) {
                // TODO: handle exception
            }
        }
                                        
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
        ArrayList<String> strDecode;

        if(true){//loop through each char
            strDecode.add(decodeRecur(s[i], root));
        }
    }

    private String[] decodeRecur(String c, String bString, TNode t) {
        String[] foundCharAndBString = {"", ""}; //0 will be the character at the leaf, 1 will be the bitstring
        if(t == null)
            return null;

        foundCharAndBString = decodeRecur(c, bString + "0", t.left);
        
        if(t.data == c || foundCharAndBString[0] == c){
            foundCharAndBString[0] = c;
            if(bString.length() > foundCharAndBString[1].length())
                foundCharAndBString[1] = bString;
            return foundCharAndBString;
        }
        
        foundCharAndBString = decodeRecur(c, bString + "1", t.right);
        
        if(t.data == c || foundCharAndBString[0] == c){
            foundCharAndBString[0] = c;
            if(bString.length() > foundCharAndBString[1].length())
                foundCharAndBString[1] = bString;
            return foundCharAndBString;
        }


        if(true){//loop through each char
            
        }
    }

    public void printTree() {
        printTree(root);
    }

    public void optimize() {
        // your optimize method code here
    }
    
    public ArrayList<String> getCodewords(){
        
        ArrayList<String> codewords = new ArrayList<String>();
        getCodewordsRecur(root, "", codewords);
        return codewords;        
    }
    
    private ArrayList<String> getCodewordsRecur(TNode t, String word, ArrayList<String> codewords){   //word is the string that contains the 0s and 1s of the path so far
        if (t == null)
            return codewords;
        
        codewords = getCodewordsRecur(t.left, word + '0', codewords);

        //following a return due to a null node, check if at a leaf
        if(t.left == null && t.right == null)
            codewords.add(word);        //adds the correct word bc if you go into a node that doesnt exist, immediately return as have the word before 0 or 1 was added
        
        codewords = getCodewordsRecur(t.right, word + '1', codewords);

        return codewords;
    }
    

    public String[] toArray() {
        ArrayList<TNode> nodeList = new ArrayList<TNode>();
        TNode t;
        nodeList.add(null);
        nodeList.add(root);
        
        for(int i = 1; i < nodeList.size(); i++){
            t = nodeList.get(i);
            if(t == null)
                continue;
            nodeList.add(t.left);
            nodeList.add(t.right);
        }

        String[] treeAsArr = new String[nodeList.size()];
        for(int i = 0; i < nodeList.size(); i++){
            treeAsArr[i] = nodeList.get(i).data;
        }

        return treeAsArr;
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
