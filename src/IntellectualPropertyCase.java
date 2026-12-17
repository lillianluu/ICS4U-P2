/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ljy
 */
public class IntellectualPropertyCase extends EthicsCase {
    //Declare the variable
    private String ipType;
    
    /**
     * Set up the constructors
     * @param caseTitle the case of title
     * @param description describe the information for the case
     * @param ipType
     */
    public IntellectualPropertyCase(String caseTitle, String description, String ipType) {
        super(caseTitle,description,"IntellectualPropertyCase");
        this.ipType = ipType;
    }
    
    /**
     * Create a getter method to get the ipType
     * @return the ipType
     */
    public String getipType() {
        return ipType;
    }
    
    /**
     * Displays the message to the user
     * @return the String information
     */
    @Override
    public String toString() {
       return super.toString() + "ipType: " + ipType;
    }
}
