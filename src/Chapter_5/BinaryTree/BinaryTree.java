package Chapter_5.BinaryTree;

import java.util.LinkedList;
import java.util.Queue;

public class BinaryTree<T> {
    Node<T> root;

    public BinaryTree() {
        this.root = null;
    }

    public void insert(T data) {
        Node<T> newNode = new Node<>(data);
        if (root == null) {
            root = newNode;
            return;
        }
        Queue<Node<T>> queue = new LinkedList<>();
        queue.add(root);
        Node<T> current;
        while (!queue.isEmpty()) {
            current = queue.poll();
            if (current.left == null) {
                current.left = newNode;
                return;
            } else {
                queue.add(current.left);
            }
            if (current.right == null) {
                current.right = newNode;
                return;
            } else {
                queue.add(current.right);
            }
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

    public void delete(T data) {
        if (root == null) {
            return;
        }
        if (root.left == null && root.right == null) {
            if (root.data.equals(data)) {
                root = null;
                return;
            }
        }
        Queue<Node<T>> queue = new LinkedList<>();
        queue.add(root);
        Node<T> current = null;
        Node<T> delNode = null;
        while (!queue.isEmpty()) {
            current = queue.poll();
            if (current.data.equals(data)) {
                delNode = current;
            }
            if (current.left != null) {
                queue.add(current.left);
            }
            if (current.right != null) {
                queue.add(current.right);
            }
        }
        if (delNode != null) {
            delNode.data = current.data;
            deleteDeepset(current);
        }
    }

    public void deleteDeepset(Node<T> delNode) {
        Queue<Node<T>> queue = new LinkedList<>();
        queue.add(root);
        while (!queue.isEmpty()) {
            Node<T> current = queue.poll();
            if (current.left != null) {
                if (current.left == delNode) {
                    current.left = null;
                    return;
                } else {
                    queue.add(current.left);
                }
            }
            if (current.right != null) {
                if (current.right == delNode) {
                    current.right = null;
                    return;
                } else {
                    queue.add(current.right);
                }
            }
        }
    }

}
