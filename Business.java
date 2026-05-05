// Definition of the Business class
public class Business {
    // Instance variables to store the business registration number, franchise owner, year, daily sales, and annual sales
    private int registrationNumber;
    private FranchiseOwner owner;
    private int year;
    private double dailySales;
    private double annualSales;

    // Constructor to initialize the Business object
    public Business(int registrationNumber, FranchiseOwner owner, int year, double dailySales, double annualSales) {
        this.registrationNumber = registrationNumber;
        this.owner = owner;
        this.year = year;
        this.dailySales = dailySales;
        this.annualSales = annualSales;
    }

    // Getters and setters for Business instance variables

    // Getter for retrieving the business registration number
    public int getRegistrationNumber() {
        return registrationNumber;
    }

    // Setter for updating the business registration number
    public void setRegistrationNumber(int registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    // Getter for retrieving the franchise owner of the business
    public FranchiseOwner getOwner() {
        return owner;
    }

    // Setter for updating the franchise owner of the business
    public void setOwner(FranchiseOwner owner) {
        this.owner = owner;
    }

    // Getter for retrieving the year of establishment of the business
    public int getYear() {
        return year;
    }

    // Setter for updating the year of establishment of the business
    public void setYear(int year) {
        this.year = year;
    }

    // Getter for retrieving the daily sales of the business
    public double getDailySales() {
        return dailySales;
    }

    // Setter for updating the daily sales of the business
    public void setDailySales(double dailySales) {
        this.dailySales = dailySales;
    }

    // Getter for retrieving the annual sales of the business
    public double getAnnualSales() {
        return annualSales;
    }

    // Setter for updating the annual sales of the business
    public void setAnnualSales(double annualSales) {
        this.annualSales = annualSales;
    }

    // Overriding the toString() method to provide a string representation of the Business object
    @Override
    public String toString() {
        return "Registration Number: " + registrationNumber +
                "\nOwner: " + owner.getName() +
                "\nYear: " + year +
                "\nDaily Sales: " + dailySales +
                "\nAnnual Sales: " + annualSales;
    }
}