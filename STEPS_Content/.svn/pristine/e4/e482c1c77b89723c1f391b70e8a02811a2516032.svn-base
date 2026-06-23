package com.webmethods.caf.studentdetails;

import com.webmethods.caf.faces.bean.*;

/**
 * The HomeAddress managed bean holds home address relating to the student.
 */
public class HomeAddress extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	/**
	 * Field holds the Outside UK flag for a home address
	 */
	private String outsideUK;
    /**
	 * This managed bean holds the actual address details and start and end dates
	 */
	private Address homeAddressDetails;
	/**
	 * This method reverts all variables to an initial state. It also invokes the release() method on any child managed beans.
	 */
	protected void release() {
		this.outsideUK = "";
		this.homeAddressDetails = new Address();
		this.homeAddressDetails.release();
	}
	public Address getHomeAddressDetails() {
		return homeAddressDetails;
	}
	public void setHomeAddressDetails(Address homeAddressDetails) {
		this.homeAddressDetails = homeAddressDetails;
	}
	public String getOutsideUK() {
		return outsideUK;
	}
	public void setOutsideUK(String outsideUK) {
		this.outsideUK = outsideUK;
	}
    


}