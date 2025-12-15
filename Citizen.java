
/**
 * The Citizen class represents a basic citizen with a first and last name.
 * This class is designed to be extended by other classes, such as CarOwner.
 *
 * @author David Castaneda, dcastaneda
 * @version v1.0
 */
public class Citizen
{
    private String firstName;
    private String lastName;
    /**
     * No arg constructor
     */
    public Citizen()
    {
        firstName = "No Name";
        lastName = "No Name";
    }

    /**
     * Paramaterized constructor
     * Initializes the citizen's first and last name.
     * 
     * @param firstName the citizen's first name
     * @param lastName the citizen's last name
     */
    public Citizen (String firstName, String lastName)
    {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    /**
     * Setter for firstName
     * @param firstName the first name to assign
     */
    public void setFirstName(String firstName) 
    {
        this.firstName = firstName;
    }

    /**
     * Getter for firstName
     * @return the citizen's first name
     */
    public String getFirstName(String firstName) 
    {
        return firstName;
    }

    /**
     * Setter for lastName
     * @param lastName the last name to assign
     */
    public void setlastName(String firstName) 
    {
        this.lastName = lastName;
    }

    /**
     * Getter for lastName
     *  @return the citizen's last name
     */
    public String getlastName(String lastName) 
    {
        return lastName;
    } 

    /**
     *  Override toString for Citizen
     * @return the citizen's full name
     */
    public String toString()
    {
        return firstName + " " + lastName;
    }
}//end Citzen class.

