package springbootproxies.classes;

import lombok.Data;
import lombok.AllArgsConstructor; // 1. Adds constructor automatically

@Data
@AllArgsConstructor // 2. This creates the constructor for you!
public class Man implements Person {
    private String name;
    private int age;
    private String city;
    private String country;

    // Note: I deleted the manual constructor and getName()
    // because Lombok handles them now. Less code is better!

    @Override
    public void introduce() {
        // Added space after "is"
        System.out.println("My name is " + this.name);
    }

    @Override
    public void sayAge() {
        // Added spaces around the age
        System.out.println("I'm " + this.age + " years old");
    }

    @Override
    public void sayWhereFrom() {
        // Added spaces and a comma
        System.out.println("And I'm from " + this.city + ", " + this.country);
    }
}