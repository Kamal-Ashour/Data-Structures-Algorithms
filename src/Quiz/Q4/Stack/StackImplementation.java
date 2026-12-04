package Quiz.Q4.Stack;
/*
    Implement a Stack using an array with a fixed capacity.
        Your implementation must include:
            1.push(int action) : Insert a new action.
            2.pop() : Remove and return the top action.
            3.peek() : Return the top action without removing it.
            4.isEmpty() : Check whether the stack is empty.
            5.isFull() : Check whether the stack is full.
            6. Display an appropriate message when Stack Overflow or Stack Underflow occurs.

     Test your Stack using the following sequence:
        - push(10)
        - push(20)
        - push(30)
        - peek()
        - pop()
        - display()
 */
public class StackImplementation {
    public static void main(String[] args) {
        Stack stack = new Stack(5);
        System.out.println("===== Push =====");
        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println("\n===== Peek =====");
        System.out.println("Top: " + stack.peek());

        System.out.println("\n===== Pop =====");
        System.out.println("Removed: " + stack.pop());

        System.out.println("\n===== Display =====");
        stack.display();

        System.out.println("\n===== Stack Information =====");
        System.out.println("Size: " + stack.size());
        System.out.println("Is Empty: " + stack.isEmpty());
        System.out.println("Is Full: " + stack.isFull());
    }
}
