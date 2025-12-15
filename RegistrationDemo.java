import java.io.IOException;
import java.util.Arrays;

/**
 * RegistrationDemo class asks:
 * 1) Create Citizen, CarOwner, and RegistrationMethods objects passing arguments to constructors.
 * 2) Use appropriate setters and getters.
 * 3) Print out each of the citizen and vehicle objects.
 * 
 * @author Daniela Kolacheva, dkolacheva@student.sdccd.edu
 * @version v1.0
 * @since 12/14/2025
 */
public class RegistrationDemo{
    public static void main(String[] args) throws Exception{
        //Set to return of getArraySize()
        int size;
        //Create a RegistrationMethods object called dmv.
        RegistrationMethods dmv = new RegistrationMethods();
        //Invoke setFileNames( ) using the object created above.
        dmv.setFileNames();
        //Invoke getArraySize( ) and assign to a previously created int var (ie size).
        size = dmv.getArraySize();
        //Create a CarOwner[ ] called ltState set to size from above step.
        CarOwner[] ltState = new CarOwner[size];
        //Invoke processTextToArray( ) passing in ltState as an argument.
        dmv.processTextToArray(ltState);
        //Invoke printArrayToFile( ) passing the appropriate arguments - ltState and "List of Car Owners".
        dmv.printArrayToFile("List of Car Owners", ltState);
        //Use flagOverdueOwners( ) to create a new CarOwner[ ] whose registration is over 1 yr old that is 
        //assigned to CarOwner[ ] overdue based on passing in ltState as an argument.
        CarOwner[] overdue = dmv.flagOverdueOwners(ltState);
        //Use the appropriate RegistrationMethods method to print overdue with the String header "Owners with Expired Registration".
        dmv.printArrayToFile("Owners with Expired Registration", overdue);
        //Use flagAlmostDueOwners( ) to create a new CarOwner[ ] whose registration will expire within the next 3 months or less
        //but is not over one year old (registrations that are 10-12 months old) that is assigned to CarOwner[] 
        //almostDue based on the array ltState.
        CarOwner[] almostDue = dmv.flagAlmostDueOwners(ltState);
        //Use the appropriate RegistrationMethods method to print almostDue with the 
        //String header "Owners with registration expiring in three months or less."
        dmv.printArrayToFile("Owners with registration expiring in three months or less", almostDue);
        //Use getOutputFileName() to get the path of the output and then print out to the screen where the output file is located.
        System.out.println("The output file can be found at: " + dmv.getOutputFileName());
    }
}