package lab1;

import java.util.ArrayList;
import java.lang.Math;
//TODO make a bunch of base cases where the tree is only size one or something

public class BinTree {
    private TNode root;

    public BinTree(String[] a) throws IllegalArgumentException {
        //Each String in the array a is a binary sequence (contains only 0’s and 1’s) representing a codeword. The codeword stored in a[i] corresponds to the alphabet symbol ci
        //first check if the array is valid
        //can be brute forced by going through the array which is O(n^2)
        //can be done by sorting which is O(L*nlog(n)) where L is the length of the longest bitstring
        //best solution is doing it while building the tree O(L*n)
        //[0,00] for 00 you encounter a leaf
        //[00,0] for 0 you encounter an internal node
        
        root = new TNode(null, null, null);
        
        TNode curr;
        IllegalArgumentException prefVio = new IllegalArgumentException("Prefix condition violated!"), binVio = new IllegalArgumentException("Invalid argument!");
        char[] bString;
        int c;          
        for (int i = 0; i < a.length; i++) {        //i is the index of the bitstring we are checking
            bString = a[i].toCharArray();
            curr = root;

            for (int l = 0; l < a[i].length(); l++) {   //l is the index for which bit we are checking
                c = bString[l];     //typecasts the bit char 0 or 1 to its ascii since c declared as int
                
                if (c == 48) {          //ascii for 0
                    if (curr.left == null) {
                        curr.left = new TNode(null, null, null);
                        if(l == bString.length - 1)
                            curr.left.data = "c" + i;   //i should be a string 0 or 1, pitfall prevention
                    }
                    else if(curr.left.data != null)         //following a backtrack, if a child node exists on the left it should be internal. if not prefix free is violated
                        throw prefVio;
                    
                    curr = curr.left;
                }
                else if (c == 49) {     //ascii for 1
                    if (curr.right == null) {
                        curr.right = new TNode(null, null, null);
                        if(l == bString.length - 1)
                            curr.right.data = "c" + i;
                    }
                    else if(curr.right.data != null)
                        throw prefVio;

                    curr = curr.right;
                }
                else      //if one of the characters in the string is not a 0 or 1 its invalid
                    throw binVio;

            }
        }
    }    

    public void printTree() {
        printTree(root);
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
        //nodeList.add(null);
        nodeList.add(root);
        
        for(int i = 0; i < nodeList.size(); i++){
            t = nodeList.get(i);
            if(t == null && t != root)
                continue;
            else if(i == nodeList.size() - 1 || i == nodeList.size() - 1)
                break;
            else{
                nodeList.add(t.left);
                nodeList.add(t.right);
            }
        }

        String[] treeAsArr = new String[nodeList.size() + 1];
        treeAsArr[0] = null;
        
        for(int i = 0; i < nodeList.size(); i++){
            if(nodeList.get(i) == null)
                treeAsArr[i + 1] = null;
            else if(nodeList.get(i).left != null && nodeList.get(i).right != null)
                treeAsArr[i + 1] = "I";
            else
                treeAsArr[i + 1] = nodeList.get(i).data;
        }

        /*Output: [null, I, c0, I, null, null, c1, c2, null, null, null, null]
        Expect: [null, I, c0, I, null, null, c1, c2] FIX THE 4 NULLS*/
        //[null, I, c0, c1, null, null, c1, c2]
        return treeAsArr;
    }

    public String encode(ArrayList<String> a) {
        String encodeString = "";

        for (String ci : a) {
            encodeString += (encodeAll(ci));
        }

        return encodeString;
    }

    private String encodeAll(String ci) {
        String treeArr[] = toArray(), bString = "";
        ArrayList<Character> treeTravStack = new ArrayList<Character>();
        char trav;
        int currIndex;

        for (currIndex = 0; currIndex < treeArr.length; currIndex++) {
            if (treeArr[currIndex] == ci)
                break;
        }

        while(currIndex != 1){
            currIndex = Math.floorDiv(currIndex, 2);
            if(currIndex % 2 == 0)
                treeTravStack.add('l');
            else
                treeTravStack.add('r');
        }

        while(!treeTravStack.isEmpty()){
            trav = treeTravStack.get(treeTravStack.size() - 1);
            treeTravStack.remove(treeTravStack.size() - 1);
            treeTravStack.trimToSize();

            if(trav == 'l')
                bString += "0";
            else if(trav == 'r')
                bString += "1";
        }    
        
        return bString;

        /* String[] foundCharAndBString = {"",""};
        
        if(bString != ""){
            foundCharAndBString[0] = c; //0 will be the character at the leaf, 1 will be the bitstring
            foundCharAndBString[1] = bString;
        }

        if(t == null)
            return foundCharAndBString;

        foundCharAndBString = encodeRecur(c, bString + "0", t.left);
        
        if(t.data == c || foundCharAndBString[0] == c){
            foundCharAndBString[0] = c;
            if(bString.length() > foundCharAndBString[1].length())      //if the bString in this recursive call is larger than the bString returned we use that one
                foundCharAndBString[1] = bString;
            return foundCharAndBString;
        }
        
        foundCharAndBString = encodeRecur(c, bString + "1", t.right);
        
        if(t.data == c || foundCharAndBString[0] == c){
            foundCharAndBString[0] = c;
            if(bString.length() > foundCharAndBString[1].length())
                foundCharAndBString[1] = bString;
            return foundCharAndBString;
        }

        return foundCharAndBString;*/
    }
    
    public ArrayList<String> decode(String s) throws IllegalArgumentException {
        ArrayList<String> strDecode = new ArrayList<String>();
        String ci;
        TNode curr = root;
        IllegalArgumentException ex = new IllegalArgumentException();

        //need base case for when tree is one node


        for (char bit : s.toCharArray()) {
            if (bit == '0') {
                curr = curr.left;
            }
            else
                curr = curr.right;

            ci = decodeRecur(curr);
            try {
                if (ci.contains("c")) {
                    strDecode.add(Character.toString(bit));
                    curr = root;
                    continue;
                }
                else
                    continue;
            } 
            catch (Exception e) {
                throw ex;
            }
        }

        return strDecode;
    }

    private String decodeRecur(TNode t) {
        if(t == null)
            return null;
        return t.data;
    }

    public String toString() {
        String codewords = "";
        toStringRecur(root, "", codewords);

        codewords += " ";
        return codewords;        
    }
    
    private String toStringRecur(TNode t, String word, String codewords){   //word is the string that contains the 0s and 1s of the path so far
        if (t == null)
            return codewords;
        
        codewords = toStringRecur(t.left, word + "0", codewords);

        //following a return due to a null node, check if at a leaf
        if(t.left == null && t.right == null)
            codewords += word;        //adds the correct word bc if you go into a node that doesnt exist, immediately return as have the word before 0 or 1 was added
        
        codewords = toStringRecur(t.right, word + '1', codewords);

        return codewords;
    }
}