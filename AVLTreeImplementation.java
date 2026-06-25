import java.util.Scanner;

class AVLNode {
    int data, height;
    AVLNode left, right;

    AVLNode(int data) {
        this.data = data;
        this.height = 1;
    }
}

class AVLTree {

    AVLNode root = null;

    public int height(AVLNode node) {
        return (node == null) ? 0 : node.height;
    }

    // 🔷 INSERT
    public AVLNode insert(AVLNode node, int data) {

        if (node == null) {
            return new AVLNode(data);
        }

        if (data < node.data) {
            node.left = insert(node.left, data);
        } else if (data > node.data) {
            node.right = insert(node.right, data);
        } else {
            return node;
        }

        node.height = 1 + Math.max(height(node.left), height(node.right));

        int balance = height(node.left) - height(node.right);

        // LL
        if (balance > 1 && data < node.left.data)
            return rightrotation(node);

        // LR
        if (balance > 1 && data > node.left.data) {
            node.left = leftrotation(node.left);
            return rightrotation(node);
        }

        // RR
        if (balance < -1 && data > node.right.data)
            return leftrotation(node);

        // RL
        if (balance < -1 && data < node.right.data) {
            node.right = rightrotation(node.right);
            return leftrotation(node);
        }

        return node;
    }

    // 🔷 LEFT ROTATION
    public AVLNode leftrotation(AVLNode x) {
        AVLNode y = x.right;
        AVLNode temp = y.left;

        y.left = x;
        x.right = temp;

        x.height = 1 + Math.max(height(x.left), height(x.right));
        y.height = 1 + Math.max(height(y.left), height(y.right));

        return y;
    }

    // 🔷 RIGHT ROTATION
    public AVLNode rightrotation(AVLNode x) {
        AVLNode y = x.left;
        AVLNode temp = y.right;

        y.right = x;
        x.left = temp;

        x.height = 1 + Math.max(height(x.left), height(x.right));
        y.height = 1 + Math.max(height(y.left), height(y.right));

        return y;
    }

    // 🔷 DELETE
    public AVLNode delete(AVLNode root, int key) {

        if (root == null) return null;

        if (key < root.data) {
            root.left = delete(root.left, key);
        } else if (key > root.data) {
            root.right = delete(root.right, key);
        } else {

            // 0 or 1 child
            if (root.left == null) return root.right;
            if (root.right == null) return root.left;

            // 2 children
            root.data = min(root.right);
            root.right = delete(root.right, root.data);
        }

        root.height = 1 + Math.max(height(root.left), height(root.right));

        int balance = height(root.left) - height(root.right);

        // LL
        if (balance > 1 && height(root.left.left) >= height(root.left.right))
            return rightrotation(root);

        // LR
        if (balance > 1 && height(root.left.left) < height(root.left.right)) {
            root.left = leftrotation(root.left);
            return rightrotation(root);
        }

        // RR
        if (balance < -1 && height(root.right.right) >= height(root.right.left))
            return leftrotation(root);

        // RL
        if (balance < -1 && height(root.right.right) < height(root.right.left)) {
            root.right = rightrotation(root.right);
            return leftrotation(root);
        }

        return root;
    }

    // 🔷 MIN VALUE
    public int min(AVLNode root) {
        while (root.left != null) {
            root = root.left;
        }
        return root.data;
    }

    // 🔷 INORDER
    public void inorder(AVLNode root) {
        if (root != null) {
            inorder(root.left);
            System.out.print(root.data + " ");
            inorder(root.right);
        }
    }

    // 🔷 SEARCH
    public boolean search(AVLNode root, int key) {
        if (root == null) return false;

        if (root.data == key) return true;

        if (key < root.data)
            return search(root.left, key);
        else
            return search(root.right, key);
    }
}

public class AVLTreeImplementation {

    public static void main(String[] args) {

        AVLTree tree = new AVLTree();
        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n1.Insert 2.Delete 3.Search 4.Inorder 0.Exit");
            int ch = sc.nextInt();

            if (ch == 0) break;

            switch (ch) {

                case 1:
                    System.out.println("Enter number of elements:");
                    int n = sc.nextInt();
                    for (int i = 0; i < n; i++) {
                        tree.root = tree.insert(tree.root, sc.nextInt());
                    }
                    break;

                case 2:
                    System.out.println("Enter key:");
                    tree.root = tree.delete(tree.root, sc.nextInt());
                    break;

                case 3:
                    System.out.println("Enter key:");
                    System.out.println(tree.search(tree.root, sc.nextInt()));
                    break;

                case 4:
                    tree.inorder(tree.root);
                    System.out.println();
                    break;

                default:
                    System.out.println("Invalid choice");
            }
        }

        sc.close();
    }
}