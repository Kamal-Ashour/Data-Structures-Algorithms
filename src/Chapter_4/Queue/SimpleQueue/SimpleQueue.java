package Chapter_4.Queue.SimpleQueue;

public class SimpleQueue<T> {
    Node<T> front;
    Node<T> rear;
    int size;

    public SimpleQueue() {
        this.front = null;
        this.rear = null;
        this.size = 0;
    }

    public void enqueue(T data) {
        Node<T> newNode = new Node<>(data);
        if (IsEmpty()) {
            this.front = newNode;
        } else {
            rear.next = newNode;
        }
        rear = newNode;
        size++;
    }

    public T dequeue() {
        if (IsEmpty()) {
            return null;
        }
        T data = front.data;
        front = front.next;
        if (front == null) {
            rear = null;
        }
        size--;
        return data;
    }

    public T peek(){
        if (IsEmpty()) {
            return null;
        }
        return front.data;
    }

    public int getSize() {
        return size;
    }

    public boolean IsEmpty() {
        return this.size == 0;
    }


}
