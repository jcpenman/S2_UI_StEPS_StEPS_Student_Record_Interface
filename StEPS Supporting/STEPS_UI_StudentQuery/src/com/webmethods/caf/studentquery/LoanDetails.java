package com.webmethods.caf.studentquery;

public class LoanDetails extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private String maximumLoan;
	private String loanGiven;
	private String loanAmount;
	private String loanSignatureDate;
	private String noNINOReason;
	private String isBankrupt;
	private String NINO;
	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.maximumLoan = "";
    	this.loanGiven = "";
    	this.loanAmount = "";
    	this.loanSignatureDate = "";
    	this.noNINOReason = "";
    	this.isBankrupt = "";
    	this.NINO = "";
    }
	public String getMaximumLoan() {
		return maximumLoan;
	}
	public void setMaximumLoan(String maximumLoan) {
		this.maximumLoan = maximumLoan;
	}
	public String getLoanGiven() {
		return loanGiven;
	}
	public void setLoanGiven(String loanGiven) {
		this.loanGiven = loanGiven;
	}
	public String getLoanAmount() {
		return loanAmount;
	}
	public void setLoanAmount(String loanAmount) {
		this.loanAmount = loanAmount;
	}
	public String getLoanSignatureDate() {
		return loanSignatureDate;
	}
	public void setLoanSignatureDate(String loanSignatureDate) {
		this.loanSignatureDate = loanSignatureDate;
	}
	public String getNoNINOReason() {
		return noNINOReason;
	}
	public void setNoNINOReason(String noNINOReason) {
		this.noNINOReason = noNINOReason;
	}
	public String getIsBankrupt() {
		return isBankrupt;
	}
	public void setIsBankrupt(String isBankrupt) {
		this.isBankrupt = isBankrupt;
	}
	public String getNINO() {
		return NINO;
	}
	public void setNINO(String nino) {
		NINO = nino;
	};
}