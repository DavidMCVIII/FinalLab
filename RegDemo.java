import java.io.IOException;
import java.util.Arrays;
/**
 * The RegDemo class is the driver (main program) for the registration project.
 *
 * This program:
 * 1) Prompts the user for an input CSV file and an output file location
 * 2) Reads car owner registration data from the CSV file into an array
 * 3) Writes the full list of owners to the output file
 * 4) Creates and writes a list of owners with overdue registrations
 * 5) Creates and writes a list of owners whose registration is almost due
 * 6) Displays the output file location to the user

 *
 * @author David Castaneda 
 * @version v1.0
 */
public class RegDemo
{
    public static void main(String[] args) throws IOException
    {
        int size; //set to return of getArraySize()
        RegistrationMethods dmv = new RegistrationMethods();
        dmv.setFileNames();
        size = dmv.getArraySize();
        CarOwner[] ltState = new CarOwner[size];
        dmv.processTextToArray(ltState);
        dmv.printArrayToFile("List of Car Owners", ltState);
        CarOwner[] overDue = dmv.flagOverdueOwners(ltState);
        dmv.printArrayToFile("Owners with Expired Registration", overDue);
        CarOwner[] almostDue = dmv.flagAlmostDueOwners(ltState);
        dmv.printArrayToFile("Owners with registration expiring in three months or less", almostDue);
        System.out.println("The output file can be found at: " + dmv.getOutputFileName());
    }
}