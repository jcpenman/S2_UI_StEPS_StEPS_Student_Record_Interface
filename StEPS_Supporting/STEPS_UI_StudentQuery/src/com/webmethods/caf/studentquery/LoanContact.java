package com.webmethods.caf.studentquery;

public class LoanContact extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private String contactName;
	private String addrL1;
	private String addrL2;
	private String addrL3;
	private String postCode;
	private String teleNo;
	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.contactName = "";
    	this.addrL1 = "";
    	this.addrL2 = "";
    	this.addrL3 = "";
    	this.postCode = "";
    	this.teleNo = "";
    }
	public String getContactName() {
		return contactName;
	}
	public void setContactName(String contactName) {
		this.contactName = contactName;
	}
	public String getAddrL1() {
		return addrL1;
	}
	public void setAddrL1(String addrL1) {
		this.addrL1 = addrL1;
	}
	public String getAddrL2() {
		return addrL2;
	}
	public void setAddrL2(String addrL2) {
		this.addrL2 = addrL2;
	}
	public String getAddrL3() {
		return addrL3;
	}
	public void setAddrL3(String addrL3) {
		this.addrL3 = addrL3;
	}
	public String getPostCode() {
		return postCode;
	}
	public void setPostCode(String postCode) {
		this.postCode = postCode;
	}
	public String getTeleNo() {
		return teleNo;
	}
	public void setTeleNo(String teleNo) {
		this.teleNo = teleNo;
	};
}