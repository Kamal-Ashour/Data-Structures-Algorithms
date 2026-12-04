package Quiz.Q5.SimpleQueue;
/*
    Part A: Simple Queue
        1. Implement a Simple Queue using an array.
        2. Include enqueue() , dequeue() , and display() .
        3. Test it by inserting three student IDs and removing one.
 */
public class SimpleQueueImplementation {
    public static void main(String[] args) {
        SimpleQueue<Integer> queue = new SimpleQueue<>();

        System.out.println("===== Enqueue =====");
        queue.enqueue(101);
        queue.enqueue(102);
        queue.enqueue(103);

        System.out.println("Size: " + queue.getSize());

        System.out.println("\n===== Peek =====");
        System.out.println("Front: " + queue.peek());

        System.out.println("\n===== Dequeue =====");
        System.out.println("Removed: " + queue.dequeue());

        System.out.println("\n===== Display =====");

        Node<Integer> current = queue.front;

        if (queue.IsEmpty()) {
            System.out.println("Queue Is Empty");
        } else {
            while (current != null) {
                System.out.print(current.data + " ");
                current = current.next;
            }
            System.out.println();
        }

        System.out.println("\nSize: " + queue.getSize());
    }
}


