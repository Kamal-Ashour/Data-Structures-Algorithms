package Quiz.Q5.PriorityQueue;
/*
    Part C: Priority Queue
        1. Implement a Priority Queue using arrays.
        2. Each request must contain a value and a priority.
        3. Remove the element with the highest priority first.
        4. Test the structure using at least three requests with different priorities.
 */
public class PriorityQueueImplementation {
    public static void main(String[] args) {
        PriorityQueue<Integer> queue = new PriorityQueue<>();

        System.out.println("===== Adding Requests =====");
        queue.add(101, 3);
        queue.add(102, 1);
        queue.add(103, 2);

        System.out.println("\n===== Peek =====");
        System.out.println("Next Request: " + queue.peek());

        System.out.println("\n===== Processing Requests =====");

        System.out.println("Processed: " + queue.poll());
        System.out.println("Processed: " + queue.poll());
        System.out.println("Processed: " + queue.poll());

        System.out.println("\n===== Check Empty =====");
        System.out.println("Is Empty: " + queue.IsEmpty());
    }
}
