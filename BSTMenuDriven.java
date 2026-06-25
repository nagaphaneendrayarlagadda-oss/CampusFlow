class Node {
    int data;
    Node left;
    Node right;

    Node(int data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}

public class BSTMenuDriven {

    public static Node insert(Node temp, int value) {
        if (temp == null) {
            return new Node(value);
        }
        else if (temp.data > value) {
            temp.left = insert(temp.left, value);
        }
        else {
            temp.right = insert(temp.right, value);
        }
        return temp;
    }

    void inorder(Node temp) {
        if (temp != null) {
            inorder(temp.left);
            System.out.println(temp.data);
            inorder(temp.right);
        }
    }

    void preorder(Node temp) {
        if (temp != null) {
            System.out.println(temp.data);
            preorder(temp.left);
            preorder(temp.right);
        }
    }

    void postorder(Node temp) {
        if (temp != null) {
            postorder(temp.left);
            postorder(temp.right);
            System.out.println(temp.data);
        }
    }

    public static boolean search(Node temp, int key) {
        if (temp == null) {
            return false;
        }
        else if (temp.data == key) {
            return true;
        }
        else if (temp.data > key) {
            return search(temp.left, key);
        }
        else {
            return search(temp.right, key);
        }
    }

    // Find Minimum
    static Node findMin(Node temp) {
        while (temp.left != null) {
            temp = temp.left;
        }
        return temp;
    }

    // ✅ Only ONE correct delete method
    static Node delete(Node temp, int key) {
        if (temp == null) {
            return null;
        }

        if (temp.data > key) {
            temp.left = delete(temp.left, key);
        }
        else if (temp.data < key) {
            temp.right = delete(temp.right, key);
        }
        else {
            // Case 1: No child
            if (temp.left == null && temp.right == null) {
                return null;
            }

            // Case 2: One child
            else if (temp.left == null) {
                return temp.right;
            }
            else if (temp.right == null) {
                return temp.left;
            }

            // Case 3: Two children
            else {
                Node minNode = findMin(temp.right);
                temp.data = minNode.data;
                temp.right = delete(temp.right, minNode.data);
            }
        }

        return temp;
    }

    public static void main(String[] args) {
        BSTMenuDriven bst = new BSTMenuDriven();
        Node root = null;

        root = bst.insert(root, 10);
        root = bst.insert(root, 5);
        root = bst.insert(root, 15);
        root = bst.insert(root, 2);
        root = bst.insert(root, 7);

        System.out.println("Inorder:");
        bst.inorder(root);

        System.out.println("Preorder:");
        bst.preorder(root);

        System.out.println("Postorder:");
        bst.postorder(root);

        System.out.println("\nSearch 7:");
        System.out.println(search(root, 7));

        System.out.println("\nDelete 5:");
        root = delete(root, 5);

        System.out.println("Inorder after delete:");
        bst.inorder(root);
    }
}