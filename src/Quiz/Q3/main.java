package Quiz.Q3;

import Quiz.Q3.CircularLinkedList.SinglyCircularLinkedList;
import Quiz.Q3.SingleLinkedList.SingleLinkedList;
/*
Write a Java program that implements the following structures independently:
    Part A: Singly Linked List
        1. Create a Node class containing an integer value and a next reference.
        2. Implement a Singly Linked List with the following operations:
            * Insert a node at the beginning.
            * Insert a node at the end.
            * Delete a node by value.
            * Search for a specific value.
            * Display all nodes.
        3. Test the list using the values: 101, 102, 103, 104 .
=========================================================================================
    Part B: Singly Circular Linked List
        1. Implement a separate Singly Circular Linked List.
        2. Insert at least three student IDs.
        3. Display the nodes in a circular traversal without creating an infinite loop.
 */
public class main {

    public static void main(String[] args) {

        SingleLinkedList<Integer> list = new SingleLinkedList<>();

        System.out.println("===== Singly Linked List =====");
        list.InsertAtEnd(101);
        list.InsertAtEnd(102);
        list.InsertAtEnd(103);
        list.InsertAtEnd(104);

        System.out.println("\nDisplay List:");
        list.display();

        System.out.println("\nSearch:");
        int searchValue = 103;

        if (list.Search(searchValue)) {
            System.out.println(searchValue + " Found.");
        } else {
            System.out.println(searchValue + " Not Found.");
        }

        System.out.println("\nDelete:");
        list.Delete(102);

        System.out.println("\nFinal List:");
        list.display();



        System.out.println("\n===== Singly Circular Linked List =====");

        SinglyCircularLinkedList<Integer> list_Circular = new SinglyCircularLinkedList<>();

        list_Circular.insertAtEnd(101);
        list_Circular.insertAtEnd(102);
        list_Circular.insertAtEnd(103);

        System.out.println("Circular Linked List:");
        list_Circular.display();
    }

}
