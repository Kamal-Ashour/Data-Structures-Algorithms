package Quiz.Q2;

public class Bag {

    private int[] items;
    private int Capacity;
    private int size;

    public Bag(int capacity) {
        this.Capacity = capacity;
        this.items = new int[capacity];
        this.size = 0;
    }

    public void add(int item) {
        if (isFull()) {
            System.out.println("Bag Is Full ...");
            return;
        }

        if (contains(item)) {
            System.out.println("Item Already Exists ...");
            return;
        }
        items[size] = item;
        size++;
        System.out.println(item + " Added Successfully ...");
    }

    public void remove(int item) {
        if (isEmpty()) {
            System.out.println("Bag Is Empty ...");
            return;
        }

        int index = -1;
        for (int i = 0; i < size; i++) {
            if (items[i] == item) {
                index = i;
                break;
            }
        }

        if (index != -1) {
            for (int i = index; i < size - 1; i++) {
                items[i] = items[i + 1];
            }
            size--;
            System.out.println(item + " Removed Successfully ...");
        } else {
            System.out.println("Item Not Found ...");
        }
    }

    public boolean contains(int item) {
        for (int i = 0; i < size; i++) {
            if (items[i] == item) {
                return true;
            }
        }
        return false;
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Bag Is Empty ...");
            return;
        }
        for (int i = 0; i < size; i++) {
            System.out.println("Item: " + items[i]);
        }
    }

    public boolean isFull() {
        return size == Capacity;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }
}
