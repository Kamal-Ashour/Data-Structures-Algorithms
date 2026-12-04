package Quiz.Q2;
/*
    Write a Java program that completes the following tasks:
    1. Create a one-dimensional array containing five student scores:
        85, 90, 72, 95, 80.
    2. Calculate and display the total and average scores.
    3. Create a two-dimensional array representing three students and two training assessments.
       Initialize it with sample values and display all elements.
    4. Implement a simple Bag ADT using a fixed-size array. Your Bag must support:
        add(int item)
        remove(int item)
        contains(int item)
        display()
    5. Test your Bag by
       adding at least three activity IDs,
       searching for one item,
       and removing one item.
 */


public class BagTest {
    public static void main(String[] args) {
        Bag bag = new Bag(5);
        System.out.println("========== Adding Activity IDs ==========");
        bag.add(101);
        bag.add(102);
        bag.add(103);
        System.out.println("\n========== Display Bag ==========");
        bag.display();
        System.out.println("\n========== Searching ==========");
        int searchID = 102;
        if (bag.contains(searchID)) {
            System.out.println(searchID + " Found in Bag.");
        } else {
            System.out.println(searchID + " Not Found in Bag.");
        }
        System.out.println("\n========== Removing ==========");
        bag.remove(101);
        System.out.println("\n========== Final Bag ==========");
        bag.display();
        System.out.println("\nTotal Items: " + bag.size());
    }
}
