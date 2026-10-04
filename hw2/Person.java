package hw2;

// Exercise 2 answer

public class Person implements Comparable<Person> {
    private int age;
    private String lastName, firstName;

    public Person(String firstName, String lastName, int age) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    // Compares the ages of two objects
    @Override
    public int compareTo(Person other) {
        if (this.age < other.age) return -1;
        if (this.age > other.age) return 1;
        return 0;
    }

    public static void main(String[] args) {
        Person p = new Person("John", "Doe", 12);
        
        // Simplest example to determine if p is an instance of the class
        boolean isPerson = p instanceof Person; 
        System.out.println("Is p a Person? " + isPerson);
    }
}