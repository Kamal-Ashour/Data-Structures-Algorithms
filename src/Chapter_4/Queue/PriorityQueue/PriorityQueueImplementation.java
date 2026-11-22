package Chapter_4.Queue.PriorityQueue;

public class PriorityQueueImplementation {
    public static void main(String[] args) {

        PriorityQueue<String> pq = new PriorityQueue<>();


        System.out.println("Is Empty? " + pq.IsEmpty());

        // Add four colors with different priorities
        pq.add("Red", 3);
        pq.add("Blue", 1);
        pq.add("Green", 4);
        pq.add("Yellow", 2);

        System.out.println("\nPeek: " + pq.peek());

        System.out.println("\nRemoving elements:");

        while (!pq.IsEmpty()) {
            System.out.println("Poll: " + pq.poll());
        }

        System.out.println("\nIs Empty? " + pq.IsEmpty());

        System.out.println("Peek on empty queue: " + pq.peek());
        System.out.println("Poll on empty queue: " + pq.poll());
    }
}
