package Chapter_5.BinaryTree;

public class BinaryTreeImplementation {
    public static void main(String[] args) {
        BinaryTree<Integer> numbers = new BinaryTree<>();

        System.out.println("\n========== INSERT ==========");
        numbers.insert(70);
        numbers.insert(30);
        numbers.insert(80);
        numbers.insert(15);
        numbers.insert(10);
        numbers.insert(7);
        numbers.insert(22);


        System.out.println("\n========== Before Delete ==========");

        System.out.println("\n========== ProOrder ==========");
        numbers.ProOrder();

        System.out.println("\n========== PostOrder ==========");
        numbers.PostOrder();

        System.out.println("\n========== InOrder ==========");
        numbers.InOrder();

        System.out.println("\n========== Delete -> 30 ==========");
        numbers.delete(30);

        System.out.println("\n========== After Delete ==========");

        System.out.println("\n========== ProOrder ==========");
        numbers.ProOrder();

        System.out.println("\n========== PostOrder ==========");
        numbers.PostOrder();

        System.out.println("\n========== InOrder ==========");
        numbers.InOrder();


    }
}
