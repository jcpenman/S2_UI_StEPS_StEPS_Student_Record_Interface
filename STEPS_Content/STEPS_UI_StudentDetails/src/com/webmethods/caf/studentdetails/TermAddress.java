package com.webmethods.caf.studentdetails;

import com.webmethods.caf.faces.bean.*;

/**
 * The TermAddress managed bean holds term address relating to the student.
 */
public class TermAddress extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	/**
	 * Field holds the Location that the Term Address pertains to.
	 */
	private String location;
    /**
	 * This managed bean holds the actual address details and start and end dates
	 */
	private Address termAddressDetails;

	/**
	 * This method reverts all variables to an initial state. It also invokes the release() method on any child managed beans.
	 */
	protected void release() {
		this.location = "";
		this.termAddressDetails = new Address();
		this.termAddressDetails.release();
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public Address getTermAddressDetails() {
		return termAddressDetails;
	}

	public void setTermAddressDetails(Address termAddressDetails) {
		this.termAddressDetails = termAddressDetails;
	}
}