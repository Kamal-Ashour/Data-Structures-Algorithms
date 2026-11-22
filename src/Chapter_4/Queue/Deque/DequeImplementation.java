package Chapter_4.Queue.Deque;

public class DequeImplementation {
    public static void main(String[] args) {

        Deque<Integer> deque = new Deque<>();

        System.out.println("========== CHECK EMPTY ==========");
        System.out.println("Is Empty: " + deque.IsEmpty());
        System.out.println("Size: " + deque.getSize());

        System.out.println("\n========== ADD AT FIRST ==========");
        deque.addAtFirst(10);
        deque.addAtFirst(20);
        deque.addAtFirst(30);

        display(deque);

        System.out.println("\n========== ADD AT LAST ==========");
        deque.addAtLast(40);
        deque.addAtLast(50);

        display(deque);

        System.out.println("\n========== PEEK ==========");
        System.out.println("Front: " + deque.peek());
        System.out.println("Rear: " + deque.peekLast());

        System.out.println("\n========== REMOVE AT FIRST ==========");
        System.out.println("Removed: " + deque.removeAtFirst());

        display(deque);

        System.out.println("\n========== REMOVE AT LAST ==========");
        System.out.println("Removed: " + deque.removeAtLast());

        display(deque);


        System.out.println("\n========== REMOVE ALL ==========");

        while (!deque.IsEmpty()) {
            System.out.println("Removed: " + deque.removeAtFirst());
        }


        System.out.println("\n========== FINAL CHECK ==========");
        System.out.println("Is Empty: " + deque.IsEmpty());
        System.out.println("Size: " + deque.getSize());

        System.out.println("Peek: " + deque.peek());
        System.out.println("Peek Last: " + deque.peekLast());
        System.out.println("Remove First: " + deque.removeAtFirst());
        System.out.println("Remove Last: " + deque.removeAtLast());
    }



    public static void display(Deque<Integer> deque) {

        Node<Integer> current = deque.front;

        System.out.print("Front -> ");

        while (current != null) {
            System.out.print(current.data + " <-> ");
            current = current.next;
        }

        System.out.println("null");
        System.out.println("Size: " + deque.getSize());
    }
}
