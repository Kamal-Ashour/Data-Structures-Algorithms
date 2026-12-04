package Quiz.Q5.Deque;
/*
    Part D: Deque (Double-Ended Queue)
        1. Implement a Deque using an array.
        2. Support insertion at the front and rear.
        3. Support deletion from the front and rear.
        4. Display the elements of the Deque.
 */
public class DequeImplementation {
    public static void main(String[] args) {
        Deque<Integer> deque = new Deque<>();

        System.out.println("===== Add At First =====");
        deque.addAtFirst(101);
        deque.addAtFirst(102);

        System.out.println("\n===== Add At Last =====");
        deque.addAtLast(103);
        deque.addAtLast(104);

        System.out.println("\n===== Deque Information =====");
        System.out.println("Front: " + deque.peek());
        System.out.println("Rear: " + deque.peekLast());
        System.out.println("Size: " + deque.getSize());

        System.out.println("\n===== Remove At First =====");
        System.out.println("Removed: " + deque.removeAtFirst());

        System.out.println("\n===== Remove At Last =====");
        System.out.println("Removed: " + deque.removeAtLast());

        System.out.println("\n===== Final Deque =====");
        System.out.println("Front: " + deque.peek());
        System.out.println("Rear: " + deque.peekLast());
        System.out.println("Size: " + deque.getSize());
    }
}
