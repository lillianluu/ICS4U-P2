/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ljy
 */
public class AlgorithmCase extends EthicsCase {
    //Declare the variable
    private String biasType;
    
    /**
     * Set up the constructors
     * @param caseTitle the case of title
     * @param description describe the information for the case
     * @param biasType
     */
    public AlgorithmCase(String caseTitle, String description, String biasType) {
        super(caseTitle,description,"AlgorithmCase");
        this.biasType = biasType;
    }
    
    /**
     * Create a getter method to get the biasType
     * @return the biasType
     */
    public String getBiasType () {
        return biasType;
    }
    
    /**
     * Displays the message to the user
     * @return the String information
     */
    public String toString() {
       return super.toString() + "BiasType: " + biasType;
    }
}


