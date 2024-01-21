public class PrefixFreeCodes {
    public static void main(String[] args) {
        String[] codes = {"0", "10", "110", "111"};
        Node root = createTree(codes);
        System.out.println(root);
    }

    public static Node createTree(String[] codes) {
        Node root = new Node();
        for (String code : codes) {
            Node current = root;
            for (char c : code.toCharArray()) {
                if (c == '0') {
                    if (current.left == null) {
                        current.left = new Node();
                    }
                    current = current.left;
                } 
                 else {
                    if (current.right == null) {
                        current.right = new Node();
                    }
                    current = current.right;
                }
            }
        }
        return root;
    }

    static class Node {
        Node left;
        Node right;
    }

    public ArrayList<String> getCodewords(){
        //recursive function is defined within non-overloaded function to make var codewords have global scope
        private void getCodewords(TNode t, String word){   //word is the string that contains the 0s and 1s of the path so far
            if (t == null)
                return;
            
            return getCodewordsRecur(t.left, word += '0');
    
            //following a return due to a null node, check if at a leaf
            if(t.left == null && t.right == null)
                codewords.add(word);
            
            return getCodewordsRecur(t.right, word += '1');
        }

        ArrayList<String> codewords = new ArrayList<String>();
        getCodewordsRecur(root, '');
        return codewords;        
    }


    public String[] toArray() {
        ArrayList<String> treeAsArray = new ArrayList<String>();
        treeAsArray.add(null);
        
        
        public void lvlOrder(TNode t) {
            if (t == null)
                return;

            ArrayList<TNode> queue = new ArrayList<TNode>();
            queue.add(t);
               
                if (node.left != null)
                    queue.add(node.left);

                if (node.right != null)
                    queue.add(node.right);
        }
        
        lvlOrder(root);
    }
}
