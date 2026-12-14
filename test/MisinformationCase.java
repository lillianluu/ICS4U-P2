/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ljy
 */
public class MisinformationCase extends EthicsCase {
    //Declare the variable
    private String mediaType;
    
    /**
     * Set up the constructors
     * @param caseTitle the case of title
     * @param description describe the information for the case
     * @param mediaType
     */
    public MisinformationCase(String caseTitle, String description, String mediaType) {
        super(caseTitle,description,"MisinformationCase");
        this.mediaType = mediaType;
    }
    
    /**
     * Create a getter method to get the mediaType
     * @return the mediaType
     */
    public String getMediaType () {
        return mediaType;
    }
    
    /**
     * Displays the message to the user
     * @return the String information
     */
    public String toString() {
       return super.toString() + "mediaType: " + mediaType;
    }
}
