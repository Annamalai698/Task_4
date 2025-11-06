import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        ArrayList<String> days = new ArrayList<>();
        days.add("Sunday");
        days.add("Monday");
        days.add("Tuesday");
        days.add("Wednesday");
        days.add("Thursday");
        days.add("Friday");
        days.add("Saturday");

        System.out.print("Enter day index: "); 

        try {

            int i = in.nextInt();
            System.out.println(days.get(i));

        } 
        catch (IndexOutOfBoundsException e) {

            System.out.println("Invalid index! Enter 0-6.");

        }

        in.close();
    }
}