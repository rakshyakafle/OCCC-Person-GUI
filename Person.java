//Rakshya Kafle

import java.io.Serializable;

public class Person implements Serializable {
    private String firstName, lastName;
    private OCCCDate dob;

    public Person(String firstName, String lastName, OCCCDate dob) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.dob = dob;
    }

    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getName() { return firstName + " " + lastName; }

    @Override
    public String toString() {
        return "[Person] " + getName() + " (" + dob + ")";
    }
}