package Quiz.Q4.Stack;

public class Stack {
    private int[] items;
    private int size;
    private int capacity;
    private int top;

    public Stack(int capacity) {
        this.capacity = capacity;
        this.items = new int[capacity];
        this.size = 0;
        this.top = -1;
    }

    public void push(int action) {
        if (isFull()) {
            System.out.println("Stack Overflow!");
            return;
        }
        top++;
        items[top] = action;
        size++;
    }

    public int pop() {
        if (isEmpty()) {
            System.out.println("Stack Underflow!");
            return -1;
        }
        int data = items[top];
        top--;
        size--;
        return data;
    }


    public int peek() {
        if (isEmpty()) {
            System.out.println("Stack Is Empty!");
            return -1;
        }
        return items[top];
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Stack Is Empty!");
            return;
        }
        for (int i = top; i >= 0; i--) {
            System.out.println(items[i]);
        }
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == capacity;
    }

    public int size() {
        return size;
    }
}
