/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ljy
 */
public class Verdict {
    //Store the case title, student verdict, reason
    private String caseTitle;
    private String studentVerdict;
    private String reason;
    /**
     * create a verdict constructor to create verdict
     */
    public Verdict() {
    }
    /**
     * create a verdict constructor using the three informations
     * @param caseTitle the case of title
     * @param verdict the student's choice
     * @param reason the student's reason for the choice
     */
    public Verdict(String caseTitle, String verdict, String reason) {
        this.caseTitle = caseTitle;
        this.studentVerdict = verdict;
        this.reason = reason;
    }
    /**
     * create a setter method to set case title
     * @param title the title of the case
     */
    public void setCaseTitle(String title) {
        this.caseTitle = title;
    }
    /**
     * create a getter method to get the case title
     * @return the case title
     */
    public String getCaseTitle() {
        return caseTitle;
    }
        /**
     * create a setter method to set the reason of student's choice
     * @param reason that the reason of student's choice
     */
    public void setReason(String reason) {
        this.reason = reason;
    }
    /**
     * create a getter method to get the reason of student's choice
     * @return the reason of student's choice
     */    
    public String getReason() {
        return reason;
    }
    /**
     * create a setter method to set the student's verdict
     * @param verdict that the student verdict
     */    
    public void setStudentVerdict(String verdict) {
        this.studentVerdict = verdict;
    }
    /**
     * create a getter method to get the student's verdict
     * @return verdict that the student verdict
     */    
    public String getStudentVerdict() {
        return studentVerdict;
    }
    /**
     * create a string method to return the information
     * @return the string information
     */
     public String toString() {
        return "Case Title: " + caseTitle + "Verdict: " + studentVerdict + "Reason: " + reason;
    }
}
