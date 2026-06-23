package com.webmethods.caf.studentquery;

public class HomeAddress extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private String outsideUK;
    private Address homeAddressDetails;
	/**
	 * Override this method to release any resources associated with this session.
	 * Please note, the FacesContext is not valid for this function 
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