package com.webmethods.caf.studentquery;

public class Instalment extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private String awardTypeDescription;
	private String adhocType;
	private String dueDate;
	private String amount;
	private String contributionAmount;
	private String recoveredAmount;
	private String netAmount;
	private String paymentMethod;
	private String paid;
	private String returned;
	
	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.awardTypeDescription = "";
    	this.adhocType = "";
    	this.dueDate = "";
    	this.amount = "";
    	this.contributionAmount = "";
    	this.recoveredAmount = "";
    	this.netAmount = "";
    	this.paymentMethod = "";
    	this.paid = "";
    	this.returned = "";
    }
	/**
	 * @return the adhocType
	 */
	public String getAdhocType() {
		return adhocType;
	}
	/**
	 * @param adhocType the adhocType to set
	 */
	public void setAdhocType(String adhocType) {
		this.adhocType = adhocType;
	}
	public String getAwardTypeDescription() {
		return awardTypeDescription;
	}
	public void setAwardTypeDescription(String awardTypeDescription) {
		this.awardTypeDescription = awardTypeDescription;
	}
	public String getDueDate() {
		return dueDate;
	}
	public void setDueDate(String dueDate) {
		this.dueDate = dueDate;
	}
	public String getAmount() {
		return amount;
	}
	public void setAmount(String amount) {
		this.amount = amount;
	}
	public String getContributionAmount() {
		return contributionAmount;
	}
	public void setContributionAmount(String contributionAmount) {
		this.contributionAmount = contributionAmount;
	}
	public String getRecoveredAmount() {
		return recoveredAmount;
	}
	public void setRecoveredAmount(String recoveredAmount) {
		this.recoveredAmount = recoveredAmount;
	}
	public String getNetAmount() {
		return netAmount;
	}
	public void setNetAmount(String netAmount) {
		this.netAmount = netAmount;
	}
	public String getPaymentMethod() {
		return paymentMethod;
	}
	public void setPaymentMethod(String paymentMethod) {
		this.paymentMethod = paymentMethod;
	}
	public String getPaid() {
		return paid;
	}
	public void setPaid(String paid) {
		this.paid = paid;
	}
	public String getReturned() {
		return returned;
	}
	public void setReturned(String returned) {
		this.returned = returned;
	}
}