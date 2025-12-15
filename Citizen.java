/**
 * Citizen class asks:
 * 1) To store first and last names and provide behavior for subclass.
 * 2) Subclass includes CarOwner.
 *
 * @author Daniela Kolacheva, dkolacheva@student.sdccd.edu
 * @version v1.0
 * @since 12/14/2025
 */
public class Citizen{
    //instance var
    private String firstName;
    private String lastName;
    
    /**
     * This is a no arg constructor for objects of class Citizen.
     */
    public Citizen(){
        firstName = "No Name";
        lastName = "No Name";
    }
    
    /**
     * This constructor stores a first and last name objects for class Citizen.
     * @param inFirst The first name of the person.
     * @param inLast The last name of the person.
     */
    public Citizen(String inFirst, String inLast){
        this.firstName = inFirst;
        this.lastName = inLast;
    }
    
    /**
     * This constructor sets a first name.
     * @param inFirst The new first name of the person.
     */
    public void setFirstName(String inFirst){
        this.firstName = inFirst;
    }
    
    /**
     * This constructor sets a last name.
     * @param inLast The new last name of the person.
     */
    public void setLastName(String inLast){
        this.lastName = inLast;
    }
    
    /**
     * This constructor gets a first name.
     * @retrun The first name of the person.
     */
    public String getFirstName(){
        return firstName;
    }
    
    /**
     * This constructor gets a last name.
     * @retrun The last name of the person.
     */
    public String getLastName(){
        return lastName;
    }
    
    /**
     * This constructor is Citizen toString().
     * @return The toString containing the first and last names.
     */
    @Override
    public String toString(){
        return firstName + " " + lastName;
    }
}//end Citizen class