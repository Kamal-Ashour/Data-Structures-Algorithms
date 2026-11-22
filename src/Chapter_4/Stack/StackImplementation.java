package Chapter_4.Stack;

public class StackImplementation {
    public static boolean IsBalanced(String exp) {
        Stack<Character> stack = new Stack<>();
        for (char ch : exp.toCharArray()) {
            if (ch == '(') {
                stack.push(ch);
            } else if (ch == ')') {
                if (stack.isEmpty()) {
                    return false;
                } else {
                    stack.pop();
                }
            }
        }
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        String exp1 = "(2+3)*(4-1)";
        String exp2 = "2+3)*((4-1)";
        String exp3 = "(2+3)*(4-1))";
        System.out.println("Exp 1 "+ IsBalanced(exp1));
        System.out.println("Exp 2 "+ IsBalanced(exp2));
        System.out.println("Exp 3 "+ IsBalanced(exp3));
    }
}
