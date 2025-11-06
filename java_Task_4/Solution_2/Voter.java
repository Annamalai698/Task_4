
class Voter {
    int voterId;
    String name;
    int age;

    Voter(int voterId, String name, int age) throws InvalidAgeException {

        this.voterId = voterId;
        this.name = name;

        if (age < 18) {

            throw new InvalidAgeException("invalid age for voter");

        } else {
            this.age = age;
        }
    }

    void display() {

        System.out.println("Voter ID : " + voterId);
        System.out.println("Name     : " + name);
        System.out.println("Age      : " + age);
        
    }
}
