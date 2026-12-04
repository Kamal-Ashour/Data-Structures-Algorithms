package Quiz.Q5.CircularQueue;
/*
    Part B: Circular Queue
        1. Implement a Circular Queue using an array.
        2. Include enqueue() , dequeue() , and display() .
        3. Use the modulo operator % to manage circular movement of the front and rear positions.
        4. Demonstrate how an available position can be reused after a deletion.
 */
public class CircularQueueImplementation {
    public static void main(String[] args) {
        CircularQueue<Integer> queue = new CircularQueue<>(3);

        System.out.println("===== Enqueue =====");
        queue.enqueue(101);
        queue.enqueue(102);
        queue.enqueue(103);

        System.out.println("Size: " + queue.getSize());

        System.out.println("\n===== Peek =====");
        System.out.println("Front: " + queue.peek());

        System.out.println("\n===== Dequeue =====");
        System.out.println("Removed: " + queue.dequeue());

        System.out.println("\n===== Reuse Available Position =====");
        queue.enqueue(104);

        System.out.println("Size: " + queue.getSize());

        System.out.println("\n===== Display =====");
        queue.display();
    }
}
