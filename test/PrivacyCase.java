/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ljy
 */
public class PrivacyCase extends EthicsCase {
    
    //Declare the variable
    private String dataType;
    
    /**
     * Set up the constructors
     * @param caseTitle the case of title
     * @param description describe the information for the case
     * @param dataType
     */
    public PrivacyCase(String caseTitle, String description, String dataType) {
        super(caseTitle,description,"PrivacyCase");
        this.dataType = dataType;
    }
    
    /**
     * Create a getter method to get the dataType
     * @return the dataType
     */
    public String getDataType () {
        return dataType;
    }
     
    /**
     * Displays the message to the user
     * @return the String information
     */
    public String toString() {
       return super.toString() + "dataType: " + dataType;
    }
}