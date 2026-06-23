package com.webmethods.caf.studentdetails;

import com.webmethods.caf.faces.bean.*;

/**
 * The ContactDetails managed bean holds contact information relating to the student.
 */
public class ContactDetails extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	/**
	 * This field holds the mobile phone number associated with the student.
	 */
	private java.lang.String mobileNumber;
	/**
	 * This field holds the email address associated with the student.
	 */
	private java.lang.String emailAddress;
	/**
	 * This field indicates if SLC correspondence is to be sent to the students Home or term address.
	 */
	private java.lang.String correspondenceSLC;
	/**
	 * This method reverts all variables to an initial state. It also invokes the release() method on any child managed beans.
	 */
    protected void release() {
    	this.mobileNumber = "";
    	this.emailAddress = "";
    	this.correspondenceSLC = "";
    }

	public java.lang.String getMobileNumber()  {
		
		return mobileNumber;
	}

	public void setMobileNumber(java.lang.String mobileNumber)  {
		this.mobileNumber = mobileNumber;
	}

	public java.lang.String getEmailAddress()  {
		
		return emailAddress;
	}

	public void setEmailAddress(java.lang.String emailAddress)  {
		this.emailAddress = emailAddress;
	}

	public java.lang.String getCorrespondenceSLC()  {
		
		return correspondenceSLC;
	}

	public void setCorrespondenceSLC(java.lang.String correspondenceSLC)  {
		this.correspondenceSLC = correspondenceSLC;
	};
}