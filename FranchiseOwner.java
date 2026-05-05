// Definition of the FranchiseOwner class
public class FranchiseOwner {
    // Instance variables to store the owner's name, age, and years in business
    private String name;
    private int age;
    private int businessYears;

    // Constructor to initialize the FranchiseOwner object
    public FranchiseOwner(String name, int age, int businessYears) {
        this.name = name;
        this.age = age;
        this.businessYears = businessYears;
    }

    // Getters and setters for FranchiseOwner instance variables

    // Getter for retrieving the name of the franchise owner
    public String getName() {
        return name;
    }

    // Setter for updating the name of the franchise owner
    public void setName(String name) {
        this.name = name;
    }

    // Getter for retrieving the age of the franchise owner
    public int getAge() {
        return age;
    }

    // Setter for updating the age of the franchise owner
    public void setAge(int age) {
        this.age = age;
    }

    // Getter for retrieving the number of years the franchise owner has been in business
    public int getBusinessYears() {
        return businessYears;
    }

    // Setter for updating the number of years the franchise owner has been in business
    public void setBusinessYears(int businessYears) {
        this.businessYears = businessYears;
    }

    // Overriding the toString() method to provide a string representation of the FranchiseOwner object
    @Override
    public String toString() {
        return "Franchise Owner: " + name + ", Age: " + age + ", Business Years: " + businessYears;
    }
}
