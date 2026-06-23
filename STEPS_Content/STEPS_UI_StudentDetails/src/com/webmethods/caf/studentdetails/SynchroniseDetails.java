package com.webmethods.caf.studentdetails;

import com.webmethods.caf.faces.bean.*;

/**
 * The SynchroniseDetails managed bean is used to contain flags to control if other managed beans should be synchronised with the results from web services after an update / insert. This allows caseworkers to correct any issues from validation without having to re-type data in further attempts.
 */
public class SynchroniseDetails extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	/**
	 * Field holds the flag to indicate if PersonalDetails should be synchronised.
	 */
	private java.lang.Boolean personalDetails;
	/**
	 * Field holds the flag to indicate if ContactDetails should be synchronised.
	 */
	private java.lang.Boolean contactDetails;
	/**
	 * Field holds the flag to indicate if BankDetails should be synchronised.
	 */
	private java.lang.Boolean bankDetails;
	/**
	 * Field holds the flag to indicate if HomeAddress should be synchronised.
	 */
	private java.lang.Boolean homeAddress;
	/**
	 * Field holds the flag to indicate if TermAddress should be synchronised.
	 */
	private java.lang.Boolean termAddress;
	/**
	 * This method reverts all variables to an initial state. It also invokes the release() method on any child managed beans.
	 */
    protected void release() {
    	this.setPersonalDetails(true);
    	this.setContactDetails(true);
    	this.setBankDetails(true);
    	this.setHomeAddress(true);
    	this.setTermAddress(true);
    }

	public java.lang.Boolean getPersonalDetails()  {
		
		return personalDetails;
	}

	public void setPersonalDetails(java.lang.Boolean personalDetails)  {
		this.personalDetails = personalDetails;
	}

	public java.lang.Boolean getContactDetails()  {
		
		return contactDetails;
	}

	public void setContactDetails(java.lang.Boolean contactDetails)  {
		this.contactDetails = contactDetails;
	}

	public java.lang.Boolean getBankDetails()  {
		
		return bankDetails;
	}

	public void setBankDetails(java.lang.Boolean bankDetails)  {
		this.bankDetails = bankDetails;
	}

	public java.lang.Boolean getHomeAddress()  {
		
		return homeAddress;
	}

	public void setHomeAddress(java.lang.Boolean homeAddress)  {
		this.homeAddress = homeAddress;
	}

	public java.lang.Boolean getTermAddress()  {
		
		return termAddress;
	}

	public void setTermAddress(java.lang.Boolean termAddress)  {
		this.termAddress = termAddress;
	};
}