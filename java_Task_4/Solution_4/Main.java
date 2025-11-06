import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {

    Map<String, Integer> maps = new HashMap<>();

    public void addStudent(String name, int grade) {

        if (name != null && grade != 0) {
            maps.put(name, grade);
            System.out.println("Student added!");

        } else {

            System.out.println("Invalid input!");
        }
    }

    public void removeStudent(String name) {

        if (maps.containsKey(name)) {
            maps.remove(name);
            System.out.println("Student removed!");

        } else {
            System.out.println("Name not found!");
        }
    }

    public void display(String name) {

        if (maps.containsKey(name)) {

            int score = maps.get(name);
            System.out.println(name + "'s grade: " + score);

        } else {
            System.out.println("No student found with that name!");
        }
    }

    public static void main(String[] args) {

        Scanner on = new Scanner(System.in);
        Main  main = new Main();
        String inp = "yes";

        do {

            System.out.println("\n1. Add Student");
            System.out.println("2. Remove Student");
            System.out.println("3. Show Grade");

            System.out.print("Enter choice: ");
            int choice = on.nextInt();
            on.nextLine();

            if (choice == 1) {

                System.out.print("Enter name: ");
                String name = on.nextLine();
                System.out.print("Enter grade: ");
                int grade = on.nextInt();
                on.nextLine();
                main.addStudent(name, grade);

            }

            if (choice == 2) {

                System.out.print("Enter name to remove: ");
                String name = on.nextLine();
                main.removeStudent(name);

            }

            if (choice == 3) {

                System.out.print("Enter name to show grade: ");
                String name = on.nextLine();
                main.display(name);

            }

            if (choice < 1 || choice > 3) {

                System.out.println("Invalid choice! Choose 1-3 only.");
            }

            System.out.print("Continue? (yes/no): ");
            inp = on.nextLine();

        } while (inp.equalsIgnoreCase("yes"));
    }
}