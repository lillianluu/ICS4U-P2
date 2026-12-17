/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ljy
 */
public class EthicsCase {
    //Store case title, description, category and verdict
    private String caseTitle;
    private String description;
    private String category;
    public Verdict verdict;
    /**
     * create a EthicsCase constructor using the three informations
     * @param caseTitle the case of title
     * @param description the description  of the case
     * @param category the ethics topic the case belongs to
     */
    public EthicsCase(String caseTitle, String description, String category) {
        this.caseTitle = caseTitle;
        this.verdict = new Verdict();
        this.description = description;
        this.category = category;
    }
    /**
     * create a getter method to get the case title
     * @return the case title
     */   
    public String getCaseTitle() {
        return caseTitle;
    }
    /**
     * create a getter method to get the case description
     * @return the case description
     */   
    public String getCaseDescription() {
        return description;
    }
    /**
     * create a getter method to get the category
     * @return the category
     *      */   
    public String getCategory() {
        return category;
    }
    /**
     * create a string method to return the information
     * @return the string information
     */   
    public String toString() {
        return " Case Title: " + caseTitle + " Description: " + description + " Category: " + category;
    }
    
    /**
    * Displays information about different types of ethics cases.
    * @param c the EthicsCase or subclass object to display
    */
    public static void displayCase(EthicsCase c) {
        // Call the corresponding toString() method and display the information
        System.out.println(c.toString());
    }
}
