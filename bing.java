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
}
