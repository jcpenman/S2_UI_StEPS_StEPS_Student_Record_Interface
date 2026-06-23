package com.webmethods.caf.studentdetails;

import com.webmethods.caf.faces.bean.*;

/**
 * The bankDetails managed bean holds bank information relating to the student.
 */
public class BankDetails extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	/**
	 * Field holds the account number to be associated with the student
	 */
	private java.lang.String accountNumber;
	/**
	 * Field holds the sort code to be associated with the student
	 */
	private java.lang.String sortCode;
	/**
	 * This flag shows if the bank details are duplicated in another students record, intentionally or not.
	 */
	private java.lang.Boolean duplicateBankDetails;
	/**
	 * This field holds the reason bank details may be duplicated in another student, if valid
	 */
	private java.lang.String duplicateReason;
	/**
	 * This method reverts all variables to an initial state. It also invokes the release() method on any child managed beans.
	 */
    protected void release() {
    	this.accountNumber = "";
    	this.sortCode = "";
    	this.duplicateBankDetails = false;
    	this.duplicateReason = "";
    }

	public java.lang.String getAccountNumber()  {
		
		return accountNumber;
	}

	public void setAccountNumber(java.lang.String accountNumber)  {
		this.accountNumber = accountNumber;
	}

	public java.lang.String getSortCode()  {
		
		return sortCode;
	}

	public void setSortCode(java.lang.String sortCode)  {
		this.sortCode = sortCode;
	}

	public java.lang.Boolean getDuplicateBankDetails()  {
		
		return duplicateBankDetails;
	}

	public void setDuplicateBankDetails(java.lang.Boolean duplicateBankDetails)  {
		this.duplicateBankDetails = duplicateBankDetails;
	}

	public java.lang.String getDuplicateReason()  {
		
		return duplicateReason;
	}

	/**
	 * This operation gives a public method for calling the release() method, essentially clearing the bank details
	 */
	public void clearBankDetails(){
		this.release();
	}	
	
	public void setDuplicateReason(java.lang.String duplicateReason)  {
		this.duplicateReason = duplicateReason;
	};
	

}