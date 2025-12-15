/**
 * CarOwner class asks:
 * 1) To extend Citizen and add vehicle registration information.
 * 2) Information includes license plate, registration month and year.
 *
 * @author Daniela Kolacheva, dkolacheva@student.sdccd.edu
 * @version v1.0
 * @since 12/14/2025
 */
public class CarOwner extends Citizen{
    //instance var
    private String license;
    private int month;
    private int year;

    /**
     * This is a no arg constructor for objects of class CarOwner.
     */
    public CarOwner(){
        super();
        license = "Not Assigned";
        month = 0;
        year = 0;
    }

    /**
     * This is a parameterized Constructor for objects of class CarOwner.
     * @param inFirst The first name of the person.
     * @param inLast The last name of the person.
     * @param inLicense The person's license plate.
     * @param inMonth The person's registration month.
     * @param inYear The person's registration year.
     */
    public CarOwner(String inFirst, String inLast, String inLicense, int inMonth, int inYear){
        super(inFirst, inLast);
        this.license = inLicense;
        this.month = inMonth;
        this.year = inYear;
    }

    /**
     * This constructor sets inLicense.
     * @param inLicense The person's license plate.
     */
    public void setLicense(String inLicense){
        this.license = inLicense;
    }

    /**
     * This constructor sets inMonth.
     * @param inMonth The person's registration month.
     */
    public void setMonth(int inMonth){
        this.month = inMonth;
    }

    /**
     * This constructor sets inYear.
     * @param inYear The person's registration year.
     */
    public void setYear(int inYear){
        this.year = inYear;
    }

    /**
     * This constructor gets License.
     * @return The person's license plate.
     */
    public String getLicense(){
        return license;
    }

    /**
     * This constructor gets Month.
     * @return The person's registration month.
     */
    public int getMonth(){
        return month;
    }

    /**
     * This constructor gets Year.
     * @return The person's registration year.
     */
    public int getYear(){
        return year;
    }

    /**
     * This constructor overrides toString to print out CarOwner.
     */
    @Override
    public String toString(){
        String output = super.toString() + 
            "\t\t" + license + "\t\t" +
            month + "/" + year;
        return output;
    }
} //end CarOwner class