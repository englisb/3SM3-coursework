package lab1;

import java.util.ArrayList;
import java.lang.Math;

public class BinTree {
    private TNode root;


    /*T(n) = O(n * l) where n is the number of strings in the input array,
    and l is the average length of each string
    because the function iterates over each character of each string once*/

    /*S(n) = O(n * l) because the function creates new nodes for each character of each string, 
    causing a usage of space  proportional to the total number of characters in all strings
     */
    public BinTree(String[] a) throws IllegalArgumentException {
        root = new TNode(null, null, null);
    
        // exception and temp storage variables
        TNode curr;
        IllegalArgumentException prefVio = new IllegalArgumentException("Prefix condition violated! Not a prefix-free."), binVio = new IllegalArgumentException("Invalid argument!");
        char[] bString;
        int c;          
    
        //iterate through array of binary strings
        for (int i = 0; i < a.length; i++) {
            bString = a[i].toCharArray();   //convert current string to character array
            curr = root;    //start at the root for each string, adding nodes upon it
    
            
            for(int l = 0; l < a[i].length(); l++) {   //traverse the bit string
                c = bString[l];     //get current char
                
                
                if (c == 48) {      //if it's '0'
                    if (curr.left == null) {    //and there's no left child, create a new node
                        curr.left = new TNode(null, null, null);
                        if(l == bString.length - 1)     //if it's on the last bit, assign a symbol ci to the leaf node
                            curr.left.data = "c" + i;
                    }
                    else if(curr.left.data != null)     //if there's already data, prefix-free is violated
                        throw prefVio;
                    
                    curr = curr.left;                   //move to left child
                }
                else if (c == 49) {             //if the current character is '1', repeat the same logic as above
                    if (curr.right == null) {
                        curr.right = new TNode(null, null, null);
                        if(l == bString.length - 1)
                            curr.right.data = "c" + i;
                    }
                    else if(curr.right.data != null)
                        throw prefVio;

                    curr = curr.right;
                }
                //if current charis not '0' or '1', violates binary string
                else
                    throw binVio;
            }
        }
    }    

    public void printTree() {
        printTree(root);
    }

    private void printTree(TNode t) {
        if (t != null) {
            printTree(t.left);
            if (t.data == null)
                System.out.print("I ");
            else
                System.out.print(t.data + " ");
            printTree(t.right);
        }
    }

    /*
     * T(n) = O(n), where n is the number of nodes in the tree
     * Each node is visited once during post-order traversal
     * 
     * S(n) = O(n * l) where n is the number of nodes and l is the average length of the codewords
     * Uses getCodewords()
    */

    public void optimize() {
        ArrayList<String> cWords = getCodewords();      //get the list of codewords for the binary tree
    
        if (cWords.size() == 2) {                   //edge case for only two codewords
            root = new TNode(null, new TNode("c0", null, null), new TNode("c1", null, null)); // completely remake the tree to contain only a root with two leaves
            return;
        }

        optimizeRecur(root);
    }
    
    private TNode optimizeRecur(TNode t) {
        //base case if the current node is null, backtrack
        if (t == null)
            return null;
        
        //recursively reassign left and right subtrees
        t.left = optimizeRecur(t.left);
        t.right = optimizeRecur(t.right);
        
        //if right child exists, return it for rearrangement
        if (t.left == null && t.right != null)
            return t.right;
        
        //same as above, but for left child
        if (t.right == null && t.left != null)
            return t.left;
        
        //if the node has 2 children, its internal and can be eliminated
        return t;
    }
    
    
    /*
     *  T(n) = O(n) where n is the total number of nodes in the tree
     *  Each node is visited exactly once
     * 
     *  S(n) = O(n * l) where n is the number of nodes and l is the average length of the codewords
     *  The recursive function will be invoked to the height of the tree at least once
     *  At each level a new codeword string of length l is created
     */

    public ArrayList<String> getCodewords(){
        ArrayList<String> codewords = new ArrayList<String>();
        getCodewordsRecur(root, "", codewords);
        return codewords;        
    }
    
    private ArrayList<String> getCodewordsRecur(TNode t, String word, ArrayList<String> codewords){   
        //base case escaping recursive function call to backtrack to leaf node
        if (t == null)
            return codewords;
        
        codewords = getCodewordsRecur(t.left, word + '0', codewords);   //recursively generate codeword for left subtree, appending 0 to current word
    
        if(t.left == null && t.right == null)       //if the current node is a leaf, add the current word to the list of codewords
            codewords.add(word);       
    
        codewords = getCodewordsRecur(t.right, word + '1', codewords);      //recursively generate codeword for right subtree, appending 1 to current word
    
        return codewords;
    }
    
    
    /*
     * T(n) = O(n), where n is the number of nodes
     * Performs level-order traversal visiting each node exactly once
     * 
     * S(n) = O(n), where n is the number of nodes
     * Stores all nodes in nodeList, which can potentially contain all nodes of the tree
     */
    public String[] toArray() {
        ArrayList<TNode> nodeList = new ArrayList<TNode>();
        TNode t;
        int i;

        nodeList.add(root);
        
        for(i = 0; i < nodeList.size(); i++){       //perform level order traversal to populate the nodeList
            t = nodeList.get(i);
            
            if(t == null && t != root)      //skip null nodes except the root
                continue;
            else{                           //add the left and right children of the current node
                nodeList.add(t.left);
                nodeList.add(t.right);
            }
        }
    
        //actual array to hold tree structure and data
        String[] treeAsArr = new String[nodeList.size() + 1], result = new String[treeAsArr.length - 4];

        treeAsArr[0] = null;            //2SI3 tree binary tree convention
        
        for(i = 0; i < nodeList.size(); i++){       //populate the array with node data
            if(nodeList.get(i) == null)
                treeAsArr[i + 1] = null;
            else if(nodeList.get(i).left != null && nodeList.get(i).right != null)
                treeAsArr[i + 1] = "I";                         //internal node
            else
                treeAsArr[i + 1] = nodeList.get(i).data;        // Leaf node
        }
    
        //find the index of the last non-null element
        i = treeAsArr.length - 1;
        while(treeAsArr[i] == null)
            i--;
    
        //copy non-null elements to the result array
        //4 extra nulls are included (children of the final 2 leaves) at the end of treeAsArr, this gets rid of them
        System.arraycopy(treeAsArr, 0, result, 0, i + 1);    
    
        return result;
    }
    
    /*
     * T(n) = O(n * h), where n is the total number of code symbols to encode and h is the height of the tree
     * For each string, the encodeAll helper method traverses up the tree to find its binary representation,
     * which can take up to h steps if the tree is unbalanced
     * 
     * S(n) = O(n * h), where n is the total number of strings to encode and h is the height of the binary tree
     * encodeAll utilizes a treeTravStack (an ArrayList) to store the traversal path, which can grow up to the height of the tree
     * toArray space complexity is also included
     */

    public String encode(ArrayList<String> a) {
        String encodeString = "";       //encoded result
    
        for (String ci : a) {           //iterate through each code symbol in the input ArrayList
            encodeString += (encodeAll(ci));    //append each corresponding codeword to the result
        }
    
        return encodeString;
    }
    
    private String encodeAll(String ci) {
        String treeArr[] = toArray();
        String bString = "";
        ArrayList<Character> treeTravStack = new ArrayList<Character>();    //initialize an ArrayList to store the traversal path to the target node
        char trav;                                      //char to track a single traversal direction (left or right)
        int currIndex;                                  //int to track the index of the current node in the treeArr
    
        //identify the index of the target node in treeArr
        for (currIndex = 0; currIndex < treeArr.length; currIndex++) {
            if (ci.equals(treeArr[currIndex]))      
                break;
        }
    
        //traverse up the tree to the root, recording the traversal path
        while(currIndex != 1){              
            if(currIndex % 2 == 0)
                treeTravStack.add('l');     
            else
                treeTravStack.add('r');     
    
            currIndex = Math.floorDiv(currIndex, 2);
        }
    
        //construct the binary representation by reversing the traversal path
        while(!treeTravStack.isEmpty()){
            trav = treeTravStack.get(treeTravStack.size() - 1);
            treeTravStack.remove(treeTravStack.size() - 1);
            
            //append 0 for a traversal left and 1 for the right
            if(trav == 'l')
                bString += "0";
            else if(trav == 'r')
                bString += "1";
        }    
        
        return bString;
    }    
    

    /*
     * T(n) = O(n), where n is the length of the input encoded string
     * decode() traverses the binary tree once for each bit in the encoded string
     * 
     * S(n) = O(1) as the function uses a constant amount of additional space regardless of the size of the encoded input string or the binary tree
     */

    public ArrayList<String> decode(String s) throws IllegalArgumentException {
        ArrayList<String> strDecode = new ArrayList<String>();      //store decoded strings
        String nodeData;                                            //store current node data during traversal
        TNode curr = root;                                          //begin traversal from root
        IllegalArgumentException ex = new IllegalArgumentException();

        for (char bit : s.toCharArray()) {                          //iterate through each char in the encoded string
            //traverse left if the bit is 0, if 1 traverse right
            if (bit == '0') {
                curr = curr.left;
            }
            else
                curr = curr.right;

            nodeData = (curr == null ? null : (curr.data == null ? "I" : curr.data));       //determine the data of the current node, or set as null if null node

            try {               //try to add the decoded string if a leaf node with data is encountered
                if (nodeData.contains("c")) {       //if the node contains a code symbol, add it to the decoded list
                    strDecode.add(nodeData);
                    curr = root;                    //reset to the root for the next string
                    continue;
                }
                else
                    continue;                   //if not a leaf node, continue traversal
            } 
            catch (Exception e) {               //catch for nonbinary string, or codeword does not exist
                throw ex;
            }
        }

        return strDecode;
    }

    /*
     * T(n) = O(n * l), where n is the number of codewords generated and l is the average length of each codeword
     * Iterates through each codeword and concatenates them to the codewordStr
     * 
     * O(n * l), where n is the number of codewords generated and l is the average length of each codeword
     * Creates a new string codewordStr to store the concatenated codewords,
     * causing space usage proportional to the number of characters in all codewords
     */

    public String toString() {
        ArrayList<String> codewords = getCodewords();
        String codewordStr = "";

        //iterate through each codeword in the list
        for (String s : codewords) {
            codewordStr += s + " ";         //concatenate the codeword with a space
        }

        return codewordStr;        
    }
}