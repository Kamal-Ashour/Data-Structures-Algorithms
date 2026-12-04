package Quiz.Q6_Q7.BinaryTree;
/*
Question 6: Tree Fundamentals, Binary Tree, and Tree Traversal

    Write a Java program that implements a Binary Search Tree.
        Use the following values to build the tree:
            50, 30, 70, 20, 40, 60, 80
        Your implementation must include:
            1. Create a Node class containing a value, a left reference, and a right reference.
            2. Implement an insertion method to build the Binary Search Tree.
            3. Implement a search method to find a given value.
            4. Implement the following tree traversal methods:
                * Preorder Traversal.
                * Inorder Traversal.
                * Postorder Traversal.
            5. Display the three traversal results.
            6. Search for the value 60 and display whether it exists.
        Additionally, include a short comment identifying the root,
         leaves, and internal nodes in your constructed tree.

Question 7: Testing, Validation, and Error Handling
    Choose any one of the data structures implemented in this examination and demonstrate:
        1. One valid operation.
        2. One invalid or boundary-case operation.
        3. An appropriate output message explaining the result.
 */
public class BinaryTreeImplementation {

    public static void main(String[] args) {
        BinaryTree<Integer> tree = new BinaryTree<>();

        tree.insert(50);
        tree.insert(30);
        tree.insert(70);
        tree.insert(20);
        tree.insert(40);
        tree.insert(60);
        tree.insert(80);

        System.out.println("========== Q6 ==========");
        System.out.println("\n===== Preorder Traversal =====");
        tree.ProOrder();
        System.out.println("\n===== Inorder Traversal =====");
        tree.InOrder();
        System.out.println("\n===== Postorder Traversal =====");
        tree.PostOrder();
        System.out.println("\n===== Search for 60 =====");

        if (tree.search(60)) {
            System.out.println("60 Exists in the BST.");
        } else {
            System.out.println("60 Does Not Exist in the BST.");
        }

        System.out.println("\n========== Q7 ==========");
        System.out.println("\n===== Valid Test Case =====");
        int validValue = 60;
        if (tree.search(validValue)) {
            System.out.println(validValue + " Exists in the BST.");
        } else {
            System.out.println(validValue + " Does Not Exist in the BST.");
        }
        System.out.println("\n===== Invalid Test Case =====");
        int invalidValue = 100;
        if (tree.search(invalidValue)) {
            System.out.println(invalidValue + " Exists in the BST.");
        } else {
            System.out.println(invalidValue + " Does Not Exist in the BST.");
        }
    }
}


