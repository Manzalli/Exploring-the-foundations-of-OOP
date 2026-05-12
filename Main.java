/**
 * Base class (Superclass) representing a generic Employee.
 * Demonstrates the concept of Encapsulation using private attributes.
 */
class Employee {
    // Private attributes: access is restricted to this class only
private String Name;
private int Age;
/**
* Action method to print the employee's registration status.
*/
    void register () {
// Concatenating strings with the private attributes        
        System.out.println(this.Name+ " has " +this.Age+ " and starts tomorrow in the work!");
    }
// --- GETTERS AND SETTERS (Encapsulation) ---

/**
* Getter for Name: Returns the current value of the name.
*/

public String getName () {
    return this.Name;
} 

/**
* Setter for Name: Updates the value of name using a parameter.
*/

public void setName (String recentName) {
    this.Name = recentName; 
}

/**
* Getter for Age: Returns the current value of the age.
*/

public int getAge() {
        return this.Age;
    }
/**
* Setter for Age: Updates age with a basic validation rule.
*/

public void setAge (int recentAge) {
    this.Age = recentAge;
// Business rule: age must be positive
    if (recentAge > 0) {
        this.Age = recentAge;
}else{
    System.out.println("Invalid age!");
}
    }
        } 
/**
* Subclass Person extending Employee.
* Demonstrates Inheritance: Person inherits all properties and methods from Employee.
*/

class Person extends Employee {

// Since it extends Employee, Person is also an Employee.
    }
/**
* Main execution class.
*/

public class Main {
    public static void main (String[] args){

// Instantiation: Creating a new object of type Person
Person p = new Person (); 
// Setting values via public Setter methods (The secure way)
    p.setName  ("Gustavo");
    p.setAge  (18);

// Executing the inherited method from the superclass
    p.register ();

// Example of retrieving data using a Getter method
System.out.println("The registered name was " +p.getName());
    }
} 