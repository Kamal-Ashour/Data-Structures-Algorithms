
package Quiz.Q6_Q7.BinaryTree;

public class BinaryTree<T> {
    Node<T> root;

    public BinaryTree() {
        this.root = null;
    }

    public void insert(T data) {
        root = insertRec(root, data);
    }

    public Node<T> insertRec(Node<T> current, T data) {
        if (current == null) {
            return new Node<>(data);
        }
        if ((Integer) data < (Integer) current.data) {
            current.left = insertRec(current.left, data);
        } else if ((Integer) data > (Integer) current.data) {
            current.right = insertRec(current.right, data);
        }

        return current;
    }

    public boolean search(T data) {
        return searchRec(root, data);
    }

    public boolean searchRec(Node<T> current, T data) {
        if (current == null) {
            return false;
        }
        if (current.data.equals(data)) {
            return true;
        }
        if ((Integer) data < (Integer) current.data) {
            return searchRec(current.left, data);
        } else {
            return searchRec(current.right, data);
        }
    }

    public void ProOrder() {
        ProOrderRec(root);
        System.out.println();
    }

    public void ProOrderRec(Node<T> node) {
        if (node == null) {
            return;
        }
        System.out.print(node.data + " ");
        ProOrderRec(node.left);
        ProOrderRec(node.right);
    }

    public void PostOrder() {
        PostOrderRec(root);
        System.out.println();
    }

    public void PostOrderRec(Node<T> node) {
        if (node == null) {
            return;
        }
        PostOrderRec(node.left);
        PostOrderRec(node.right);
        System.out.print(node.data + " ");
    }

    public void InOrder() {
        InOrderRec(root);
        System.out.println();
    }

    public void InOrderRec(Node<T> node) {
        if (node == null) {
            return;
        }
        InOrderRec(node.left);
        System.out.print(node.data + " ");
        InOrderRec(node.right);
    }
}
