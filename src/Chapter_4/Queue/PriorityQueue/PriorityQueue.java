package Chapter_4.Queue.PriorityQueue;

public class PriorityQueue<T> {
    Node<T> head;

    public PriorityQueue() {
        this.head = null;
    }

    public void add(T item, int pri) {
        Node<T> newNode = new Node<>(item, pri);
        if (head == null || pri < head.priority) {
            newNode.next = head;
            head = newNode;
        } else {
            Node<T> current = head;
            while (current.next != null && current.next.priority <= pri) {
                current = current.next;
            }
            newNode.next = current.next;
            current.next = newNode;
        }
    }

    public T poll() {
        if (IsEmpty()) {
            System.out.println();
            return null;
        }
        T data = this.head.data;
        head = head.next;
        return data;
    }

    public T peek() {
        if (IsEmpty()) {
            System.out.println();
            return null;
        }
        return this.head.data;
    }

    public boolean IsEmpty() {
        return this.head == null;
    }
}
