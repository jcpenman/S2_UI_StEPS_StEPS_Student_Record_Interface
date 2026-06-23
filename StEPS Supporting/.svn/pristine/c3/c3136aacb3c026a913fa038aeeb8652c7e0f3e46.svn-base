package com.webmethods.caf.studentquery;

public class TermAddress extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private String location;
    private Address termAddressDetails;

	/**
	 * Override this method to release any resources associated with this session.
	 * Please note, the FacesContext is not valid for this function 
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