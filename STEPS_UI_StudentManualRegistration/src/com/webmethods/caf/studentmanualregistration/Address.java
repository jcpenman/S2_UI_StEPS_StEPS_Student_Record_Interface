package com.webmethods.caf.studentmanualregistration;

public class Address extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private String postCode;
	private String houseNameNo;
	private String addrL1;
	private String addrL2;
	private String addrL3;
	private String addrL4;
	private String mailsort;
	
	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    
    }

	public String getPostCode() {
		return postCode;
	}

	public void setPostCode(String postCode) {
		this.postCode = postCode;
	}

	public String getHouseNameNo() {
		return houseNameNo;
	}

	public void setHouseNameNo(String houseNameNo) {
		this.houseNameNo = houseNameNo;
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

	public String getAddrL4() {
		return addrL4;
	}

	public void setAddrL4(String addrL4) {
		this.addrL4 = addrL4;
	}

	public String getMailsort() {
		return mailsort;
	}

	public void setMailsort(String mailsort) {
		this.mailsort = mailsort;
	};
}