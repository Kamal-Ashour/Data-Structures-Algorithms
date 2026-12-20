package Chapter_5.BinarySearchTree;

public class BinarySearchTree<T extends Comparable<T>> {
    private Node<T> root;

    public BinarySearchTree() {
        this.root = null;
    }

    public void Insert(T data) {
        root = InsertRec(root, data);
    }

    public void Delete(T data) {
        root = DeleteRec(root, data);
    }

    public boolean Search(T data) {
        return SearchRec(root, data);
    }

    private boolean SearchRec(Node<T> node, T data) {
        if (node == null) {
            return false;
        }
        if (data.compareTo(node.data) == 0) {
            return true;
        }
        if (data.compareTo(node.data) < 0) {
            return SearchRec(node.left,data);
        }
        else {
            return SearchRec(node.right,data);
        }
    }

    public Node<T> DeleteRec(Node<T> node, T data) {
        if (node == null) {
            return node;
        }
        if (data.compareTo(node.data) < 0) {
            node.left = DeleteRec(node.left, data);
        } else if (data.compareTo(node.data) > 0) {
            node.right = DeleteRec(node.right, data);
        } else {
            if (node.left == null) {
                return node.right;
            }
            if (node.right == null) {
                return node.left;
            }
            node.data = minValue(node.right);
            node.right = DeleteRec(node.right, data);
        }
        return node;
    }

    public T minValue(Node<T> node) {
        T minV = node.data;
        while (node.left != null) {
            minV = node.left.data;
            node = node.left;
        }
        return minV;
    }

    public Node<T> InsertRec(Node<T> node, T data) {
        if (node == null) {
            return new Node<>(data);
        }
        if (data.compareTo(node.data) < 0) {
            node.left = InsertRec(node.left, data);
        }
        if (data.compareTo(node.data) > 0) {
            node.right = InsertRec(node.right, data);
        }
        return node;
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
