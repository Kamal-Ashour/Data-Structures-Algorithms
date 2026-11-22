package Chapter_4.Queue.PriorityQueue;

public class Node<T> {
    T data;
    int priority;
    Node<T> next;

    public Node(T data, int priority) {
        this.data = data;
        this.priority = priority;
        this.next = null;
    }
}
