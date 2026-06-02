class Node {
    int data, height;
    Node left, right;

    Node(int d) {
        data = d;
        height = 1;
    }
}

public class AVLPercentileDemo {

    static int height(Node n) {
        return n == null ? 0 : n.height;
    }

    static Node insert(Node node, int key) {
        if (node == null)
            return new Node(key);

        if (key < node.data)
            node.left = insert(node.left, key);
        else
            node.right = insert(node.right, key);

        node.height = 1 + Math.max(height(node.left), height(node.right));

        return node;
    }

    static int countLess(Node root, int x) {
        if (root == null) return 0;

        if (root.data < x)
            return 1 + countLess(root.left, x) + countLess(root.right, x);

        return countLess(root.left, x);
    }

    static int countNodes(Node root) {
        if (root == null) return 0;
        return 1 + countNodes(root.left) + countNodes(root.right);
    }

    public static void main(String[] args) {

        int[] arr = {120,85,200,65,150,95,180,75,110,240,90};

        Node root = null;

        for(int x : arr)
            root = insert(root,x);

        int myTime = 100;

        int smaller = countLess(root,myTime);

        double percentile =
                (smaller * 100.0) / countNodes(root);

        System.out.println("Percentile = " + percentile + "%");
    }
}