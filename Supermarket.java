import java.util.Arrays;
public class Supermarket extends Business {
    private int numProducts;
    private double loyaltyUsers;
    private String[] lisDepartments;

    public Supermarket(int registrationNumber, FranchiseOwner owner, int year, double dailySales, double annualSales,
                       int numProducts, double loyaltyUsers, String[] lisDepartments) {
        super(registrationNumber, owner, year, dailySales, annualSales);
        this.numProducts = numProducts;
        this.loyaltyUsers = loyaltyUsers;
        this.lisDepartments = lisDepartments;
    }

    // Getters and setters for Supermarket instance variables

    public int getNumProducts() {
        return numProducts;
    }

    public void setNumProducts(int numProducts) {
        this.numProducts = numProducts;
    }

    public double getLoyaltyUsers() {
        return loyaltyUsers;
    }

    public void setLoyaltyUsers(double loyaltyUsers) {
        this.loyaltyUsers = loyaltyUsers;
    }

    public String[] getLisDepartments() {
        return lisDepartments;
    }

    public void setLisDepartments(String[] lisDepartments) {
        this.lisDepartments = lisDepartments;
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nNumber of Products: " + numProducts +
                "\nLoyalty Users: " + loyaltyUsers +
                "\nDepartments: " + Arrays.toString(lisDepartments);
    }
}
