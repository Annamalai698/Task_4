import java.util.Scanner;
import java.util.Stack;

public class Main {

    Stack<Integer> stack = new Stack<>();

    public void pushStack(int num) {

        stack.push(num);
        System.out.println("Pushed to stack!");

    }

    public void popStack() {

        if (!stack.isEmpty()) {

            stack.pop();
            System.out.println("Popped from stack!");

        } else {

            System.out.println("Stack empty!");
        }
    }

    public void checkEmpty() {

        if (stack.isEmpty())
            System.out.println("Stack is empty!");

        else
            System.out.println("Stack not empty!");
    }

    public static void main(String[] args) {

        Scanner on = new Scanner(System.in);
        Main main = new Main();
        String inp = "yes";

        do {

            System.out.println("\n1. Push element");
            System.out.println("2. Pop element");
            System.out.println("3. Check empty");

            System.out.print("Enter choice: ");
            int choice = on.nextInt();

            if (choice == 1) {

                System.out.print("Enter number: ");
                int num = on.nextInt();
                main.pushStack(num);

            }

            if (choice == 2) {

                main.popStack();

            }

            if (choice == 3) {

                main.checkEmpty();

            }

            if (choice < 1 || choice > 3)

                System.out.println("Invalid choice! Choose 1-3 only.");

            System.out.print("Continue? (yes/no): ");
            on.nextLine();
            inp = on.nextLine();

        } while (inp.equalsIgnoreCase("yes"));
    }
}