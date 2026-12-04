package Quiz.Q5.PriorityQueue;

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
