
/**
 * The CarOwner class represents a citizen who owns a car.
 * It extends the Citizen class by adding car-related information
 * such as the driver's license number and the registration month and year.
 *
 * @author David Castaneda 
 * @version v1.0
 *
 */
public class CarOwner extends Citizen
{
    // instance variables - replace the example below with your own
    private String license;
    private int month;
    private int year;

    /**
     * No arg constructor for CarOwner
     */
    public CarOwner()
    {
        // initialise instance variables
        super();
        license = "Not Assigned";
        month = 0;
        year = 0;
    }

    /**
     * Paramterized CarOwner constructor
     *
     * @param firstName the citizen's first name
     * @param lastName the citizen's last name
     * @param license the driver's license number
     * @param month the vehicle registration month
     * @param year the vehicle registration year
     */
    public CarOwner(String firstName, String lastName, String license, int month ,int year)
    {
        super(firstName, lastName);
        this.license = license;
        this.month = month;
        this.year = year;
    }

    /**
     * Setter for license
     *
     * @param license the driver's license number to assign     */
    public void setLicense(String license)
    {
        this.license = license;
    }

    /**
     * Getter for license
     *
     * @return the driver's license number
     */

    public String getLicense()
    {
        return license;
    }

    /**
     * Setter for month
     *
     * @param month the registration month
     */
    public void setMonth(int month)
    {
        this.month = month;
    }

    /**
     * Getter for month
     *
     * @return the registration month 
     */
    public int getMonth()
    {
        return month;
    }

    /**
     * Setter for year
     *
     * @param year the registration year  
     */
    public void setYear(int year)
    {
        this.year = year;
    }

    /**
     * Getter for year
     * @return the registration year* @param 
     */
    public int getYear()
    {
        return year;
    }

    /**
     * Returns a formatted string representing the CarOwner object.
     * Includes information from the Citizen class as well as
     * the license number and registration date.
     *  @return a formatted String describing the CarOwner
     */

    public String toString()
    {
        String output = super.toString() + "\t\t" + license + "\t\t" + month + "/" + year;
        return output;
    }
}