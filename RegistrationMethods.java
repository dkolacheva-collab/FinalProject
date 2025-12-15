import java.util.Scanner;
import java.io.*;

/**
 * RegistrationMethods class asks:
 * 1) Create Scanner to get user input.
 * 2) Set input and output file names.
 * 3) Get information for vehicles with registration that has expired or is expiring in 3 months.
 *
 * @author Daniela Kolacheva, dkolacheva@student.sdccd.edu
 * @version v1.0
 * @since 12/14/2025
 */
public class RegistrationMethods{
    //instance var
    private String inputFileName;
    private String outputFileName;

    //Constant for value of registration month and year
    public static final int REG_MONTH = 4;
    public static final int REG_YEAR = 2025;

    /**
     * This constructor is asking for input and output file paths.
     */
    public void setFileNames(){
        Scanner keyboard = new Scanner(System.in);
        File file;
        System.out.print("Provide the location of the csv file to be processed (registration.csv): ");
        inputFileName = keyboard.nextLine();
        file = new File(inputFileName);
        while(!file.exists()){
            System.out.print("Incorrect location provide location of the csv file (registration.csv): ");
            inputFileName = keyboard.nextLine();
            file = new File(inputFileName);
        }

        System.out.print("Provide a location for the output (c:/tmp/output.txt): ");
        outputFileName = keyboard.nextLine();
    }

    /**
     * This constructor returns in integer based on the number of lines in the csv file.
     */
    public int getArraySize() throws IOException{
        Scanner input = new Scanner(new File(inputFileName));
        int count = 0;
        File file = new File(inputFileName);
        String line;
        line = input.nextLine();
        while(input.hasNextLine()){
            line = input.nextLine();
            count++;
        }
        input.close();
        return count;
    }

    /**
     * This constructor adds new CarOwner object to inArray for each line of the csv file.
     */
    public void processTextToArray(CarOwner[] inArray) throws IOException{
        Scanner input = new Scanner(new File(inputFileName));
        File file = new File(inputFileName);
        int index = 0;
        String line;
        line = input.nextLine();
        while(input.hasNextLine()){
            line = input.nextLine();
            String[] parts = line.split(",");
            String last = parts[0];
            String first = parts[1];
            String license = parts[2];
            int month = Integer.parseInt(parts[3]);
            int year = Integer.parseInt(parts[4]);
            inArray[index] = new CarOwner(first, last, license, month, year);
            index++;
        }
        input.close();
    }

    /**
     * This constructor prints inMsg and inArray to a file.
     */
    public void printArrayToFile(String inMsg, CarOwner[] inArray) throws IOException{
        FileWriter file = new FileWriter(outputFileName, true);
        PrintWriter outputStream = new PrintWriter(file);
        outputStream.println(inMsg);
        for(int i=0; i<inArray.length; i++){
            CarOwner owner = inArray[i];
            outputStream.println(owner);
        }
        outputStream.println();
        outputStream.close();
    }

    /**
     * This constructor generates and returns an array for vehicles with registration that has expired for more than 12 months.
     */
    public CarOwner[] flagOverdueOwners(CarOwner[] inArray){
        int totalMonths = REG_MONTH + REG_YEAR*12;
        int count = 0;
        int index = 0;
        for(int i=0; i<inArray.length; i++){
            if(totalMonths - (inArray[i].getMonth() + inArray[i].getYear()*12) > 12){
                count++;
            }
        }

        CarOwner[] temp = new CarOwner[count];
        for(int i=0; i<inArray.length; i++){
            if(totalMonths - (inArray[i].getMonth() + inArray[i].getYear()*12) > 12){
                temp[index] = inArray[i];
                index++;
            }
        }
        return temp;
    }

    /**
     * This constructor generates and returns an array for vehicles with registration that will expire in 3 months or less.
     */
    public CarOwner[] flagAlmostDueOwners(CarOwner[] inArray){
        int totalMonths = REG_MONTH + REG_YEAR*12;
        int count = 0;
        int index = 0;
        for(int i=0; i<inArray.length; i++){
            if(totalMonths - (inArray[i].getMonth() + inArray[i].getYear()*12)>=10 &&
            totalMonths - (inArray[i].getMonth() + inArray[i].getYear()*12)<=12){
                count++;
            }
        }

        CarOwner[] temp = new CarOwner[count];
        for(int i=0; i<inArray.length; i++){
            if(totalMonths - (inArray[i].getMonth() + inArray[i].getYear()*12)>=10 &&
            totalMonths - (inArray[i].getMonth() + inArray[i].getYear()*12)<=12){
                temp[index] = inArray[i];
                index++;
            }
        }
        return temp;
    }

    /**
     * This constructor gets OutputFileName.
     * @return The output file name.
     */
    public String getOutputFileName(){
        return outputFileName;
    }
} //end RegistrationMethods class