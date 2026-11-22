package Chapter_4.Queue.SimpleQueue;

import java.util.Scanner;


public class SimpleQueueImplementation {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        SimpleQueue<Integer> queue = new SimpleQueue<>();

        int choice;

        do {
            System.out.println("\n========== SIMPLE QUEUE ==========");
            System.out.println("1. Enqueue (Add)");
            System.out.println("2. Dequeue (Remove)");
            System.out.println("3. Peek (Front)");
            System.out.println("4. Display Queue");
            System.out.println("5. Get Size");
            System.out.println("6. Is Empty?");
            System.out.println("0. Exit");
            System.out.println("==================================");
            System.out.print("Enter your choice: ");

            choice = input.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter value: ");
                    int value = input.nextInt();

                    queue.enqueue(value);

                    System.out.println("Added successfully!");
                    break;

                case 2:
                    Integer removed = queue.dequeue();

                    if (removed == null) {
                        System.out.println("Queue is empty!");
                    } else {
                        System.out.println("Removed element: " + removed);
                    }
                    break;

                case 3:
                    Integer front = queue.peek();

                    if (front == null) {
                        System.out.println("Queue is empty!");
                    } else {
                        System.out.println("Front element: " + front);
                    }
                    break;

                case 4:
                    displayQueue(queue);
                    break;

                case 5:
                    System.out.println("Queue Size: " + queue.getSize());
                    break;

                case 6:
                    if (queue.IsEmpty()) {
                        System.out.println("Queue is empty.");
                    } else {
                        System.out.println("Queue is NOT empty.");
                    }
                    break;

                case 0:
                    System.out.println("Program terminated.");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);

        input.close();
    }

    public static void displayQueue(SimpleQueue<Integer> queue) {

        if (queue.IsEmpty()) {
            System.out.println("Queue is empty!");
            return;
        }

        Node<Integer> current = queue.front;

        System.out.print("FRONT -> ");

        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }

        System.out.println("NULL <- REAR");
    }
}


