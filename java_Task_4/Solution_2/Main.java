import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        try {

            int id = in.nextInt();
            in.nextLine();
            String name = in.nextLine();
            int age = in.nextInt();

            Voter v = new Voter(id, name, age);
            v.display();
        }
        catch (InvalidAgeException e) {
            
            System.out.println(e.getMessage());
        }

        in.close();
    }
}