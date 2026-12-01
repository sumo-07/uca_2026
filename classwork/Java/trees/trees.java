// public package classwork.Java.trees;

public class trees {
    public class Node {
        public String key;
        public int value;
        public Node left;
        public Node right;

        Node(String key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    public class BST {
        private Node root;

        public void insert(String k, int v) {
            root = insert(root, k, v);
        }

        private Node insert(Node n, String k, int v) {
            if (n == null)
                return new Node(k, v);

            int cmp = k.compareTo(n.key);

            if (cmp == 0) {
                n.value = v;
            }

            else if (cmp > 0) {
                n.right = insert(n.right, k, v);
            } else {
                n.left = insert(n.left, k, v);
            }

            return n;
        }

        private int search(String k) {
            Node n = search(root, k);
            return n == null ? -1 : n.value;
        }

        private Node search(Node n, String k) {
            if (n == null)
                return new Node(k, v);

            int cmp = k.compareTo(n.key);

            if (cmp == 0) {
                return n;
            }

            else if (cmp > 0) {
                return search(n.right, k, v);
            }
            return insert(n.left, k, v);
        }
    }

}