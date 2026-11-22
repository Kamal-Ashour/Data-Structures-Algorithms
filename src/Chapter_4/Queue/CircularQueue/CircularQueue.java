package Chapter_4.Queue.CircularQueue;

public class CircularQueue<T> {
    private T[] queue;
    private int front;
    private int rear;
    private int Capacity;
    private int size;

    public CircularQueue(int capacity) {
        this.queue = (T[]) new Object[capacity];
        this.front = 0;
        this.rear = -1;
        this.Capacity = capacity;
        this.size = 0;
    }

    public void enqueue(T item) {
        if (IsFull()) {
            System.out.println("queue is full |^_^|");
        } else {
            rear = (rear + 1) % Capacity;
            queue[rear] = item;
            size++;

        }
    }

    public T dequeue() {
        T item = null;
        if (IsEmpty()) {
            System.out.println("queue is empty |^_^|");
        } else {
            item = queue[front];
            front = (front + 1) % Capacity;
            size--;
        }
        return item;
    }

    public T peek(){
        T item = null;
        if (IsEmpty()) {
            System.out.println("queue is empty |^_^|");
        } else {
            item = queue[front];
        }
        return item;
    }

    public boolean IsFull() {
        return this.size == this.Capacity;
    }

    public boolean IsEmpty() {
        return this.size == 0;
    }

    public int getSize() {
        return size;
    }
}
