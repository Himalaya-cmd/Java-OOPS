import java.util.Stack;

public class StackDemo {
    public static void main(String[] args) {
        Stack<String> stack = new Stack<>();

        stack.push("Jahnavi");
        stack.push("Aryan");
        stack.push("Rashi");

        System.out.println("Stack: " + stack);
        System.out.println("Top element: " + stack.peek());

        String popped = stack.pop();
        System.out.println("Popped element: " + popped);

        System.out.println("Is stack empty? " + stack.isEmpty());

        int position = stack.search("Aryan");
        System.out.println("Position of 'Aryan' from top: " + position);
        System.out.println(stack.peek());

        System.out.println("Final Stack: " + stack);
    }
}