import java.util.Arrays;

// Definition of the Restaurant class that extends the Business class
public class Restaurant extends Business {
    // Instance variables to store information specific to a restaurant
    private boolean driveThru;
    private boolean mobileOrdering;
    private String[] lisMeals;
    private int rating;
    private int numSeats;

    // Constructor to initialize the Restaurant object
    public Restaurant(int registrationNumber, FranchiseOwner owner, int year, double dailySales, double annualSales,
                      boolean driveThru, boolean mobileOrdering, String[] lisMeals, int rating, int numSeats) {
        // Call the superclass constructor to initialize the common business attributes
        super(registrationNumber, owner, year, dailySales, annualSales);
        this.driveThru = driveThru;
        this.mobileOrdering = mobileOrdering;
        this.lisMeals = lisMeals;
        this.rating = rating;
        this.numSeats = numSeats;
    }

    // Getters and setters for Restaurant instance variables

    // Getter for retrieving whether the restaurant has a drive-thru
    public boolean isDriveThru() {
        return driveThru;
    }

    // Setter for updating whether the restaurant has a drive-thru
    public void setDriveThru(boolean driveThru) {
        this.driveThru = driveThru;
    }

    // Getter for retrieving whether the restaurant offers mobile ordering
    public boolean isMobileOrdering() {
        return mobileOrdering;
    }

    // Setter for updating whether the restaurant offers mobile ordering
    public void setMobileOrdering(boolean mobileOrdering) {
        this.mobileOrdering = mobileOrdering;
    }

    // Getter for retrieving the list of meals offered by the restaurant
    public String[] getLisMeals() {
        return lisMeals;
    }

    // Setter for updating the list of meals offered by the restaurant
    public void setLisMeals(String[] lisMeals) {
        this.lisMeals = lisMeals;
    }

    // Getter for retrieving the rating of the restaurant
    public int getRating() {
        return rating;
    }

    // Setter for updating the rating of the restaurant
    public void setRating(int rating) {
        this.rating = rating;
    }

    // Getter for retrieving the number of seats available in the restaurant
    public int getNumSeats() {
        return numSeats;
    }

    // Setter for updating the number of seats available in the restaurant
    public void setNumSeats(int numSeats) {
        this.numSeats = numSeats;
    }

    // Overriding the toString() method to provide a string representation of the Restaurant object
    @Override
    public String toString() {
        return super.toString() +
                "\nDrive-thru: " + driveThru +
                "\nMobile Ordering: " + mobileOrdering +
                "\nMeals: " + Arrays.toString(lisMeals) +
                "\nRating: " + rating +
                "\nNumber of Seats: " + numSeats;
    }
}
