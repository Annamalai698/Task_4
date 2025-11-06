import java.util.Scanner;

class AgeNotWithinRangeException extends Exception
 {
    public AgeNotWithinRangeException(String msg) {
        super(msg);
    }
}

class NameNotValidException extends Exception
 {
    public NameNotValidException(String msg) {
        super(msg);
    }
}

class Student {
    int rollNo;
    String name;
    int age;
    String course;

    Student(int rollNo, String name, int age, String course) throws AgeNotWithinRangeException, NameNotValidException {
        this.rollNo = rollNo;
        this.course = course;

        //  age range

        if (age < 15 || age > 21) 
        {
            throw new AgeNotWithinRangeException("Age is not within the valid range (15 - 21)");

        } else {
            this.age = age;
        }

        //  name validity

        if (!name.matches("[a-zA-Z\\s]+"))
         {
            throw new NameNotValidException("Name is not valid (contains numbers or symbols)");

        } else {
            this.name = name;
        }
    }

    void display()
     {
        System.out.println("Roll No : " + rollNo);
        System.out.println("Name    : " + name);
        System.out.println("Age     : " + age);
        System.out.println("Course  : " + course);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        try {
            int roll = in.nextInt();
            in.nextLine();  
            String name = in.nextLine();
            int age = in.nextInt();
            in.nextLine();
            String course = in.nextLine();

            Student s = new Student(roll, name, age, course);
            s.display();
        }
        catch (AgeNotWithinRangeException e) {
            System.out.println(e.getMessage());
        }
        catch (NameNotValidException e) {
            System.out.println(e.getMessage());
        }

        in.close();
    }
}