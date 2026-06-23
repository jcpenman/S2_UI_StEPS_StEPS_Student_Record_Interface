package com.webmethods.caf.studentquery;

public class FeeLoanDetails extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private String maximumFeeLoan;
	private String feeLoanAmount;
	private String feeLoanCharged;
	private String feeLoanGiven;
	private String feeLoanSignatureDate;
	private String commenceSession;
	
	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.maximumFeeLoan = "";
    	this.feeLoanAmount = "";
    	this.feeLoanCharged = "";
    	this.feeLoanGiven = "";
    	this.feeLoanSignatureDate = "";
    	this.commenceSession = "";
    }

	public String getMaximumFeeLoan() {
		return maximumFeeLoan;
	}

	public void setMaximumFeeLoan(String maximumFeeLoan) {
		this.maximumFeeLoan = maximumFeeLoan;
	}

	public String getFeeLoanAmount() {
		return feeLoanAmount;
	}

	public void setFeeLoanAmount(String feeLoanAmount) {
		this.feeLoanAmount = feeLoanAmount;
	}

	public String getFeeLoanCharged() {
		return feeLoanCharged;
	}

	public void setFeeLoanCharged(String feeLoanCharged) {
		this.feeLoanCharged = feeLoanCharged;
	}

	public String getFeeLoanGiven() {
		return feeLoanGiven;
	}

	public void setFeeLoanGiven(String feeLoanGiven) {
		this.feeLoanGiven = feeLoanGiven;
	}

	public String getFeeLoanSignatureDate() {
		return feeLoanSignatureDate;
	}

	public void setFeeLoanSignatureDate(String feeLoanSignatureDate) {
		this.feeLoanSignatureDate = feeLoanSignatureDate;
	}

	public String getCommenceSession() {
		return commenceSession;
	}

	public void setCommenceSession(String commenceSession) {
		this.commenceSession = commenceSession;
	};
}