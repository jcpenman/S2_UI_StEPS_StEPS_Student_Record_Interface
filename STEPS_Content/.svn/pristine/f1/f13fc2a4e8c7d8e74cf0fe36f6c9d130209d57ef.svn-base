package com.webmethods.caf.studentdetails;

/**
 * The Address managed bean holds address information relevant to either Student Home or Term Addresses. It also holds the period that the address is valid for the student.
 */
public class Address extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	/**
	 * Postcode associated with the address.
	 */
	private String postCode;
	/**
	 * The house number or name of the address
	 */
	private String houseNameNo;
	/**
	 * The first line of the address
	 */
	private String addrL1;
	/**
	 * The second line of the address
	 */
	private String addrL2;
	/**
	 * The third line of the address
	 */
	private String addrL3;
	/**
	 * The fourth line of the address
	 */
	private String addrL4;
	/**
	 * The land line telephone number associated with the address
	 */
	private String telephoneNumber;
	/**
	 * The start date the address is relevant to the student.
	 */
	private String startDate;
    /**
	 * The end date the address is relevant to the student.
	 */
	private String endDate;
    
    /**
	 * The address number relates to the position of this address in the list of address for a student .
	 */
	private Integer addressNumber;
    
    /**
	 * This method reverts all variables to an initial state. It also invokes the release() method on any child managed beans.
	 */
	protected void release() {
		this.addressNumber = 0;
		this.postCode = "";
		this.houseNameNo = "";
		this.addrL1 = "";
		this.addrL2 = "";
		this.addrL3 = "";
		this.addrL4 = "";
		this.telephoneNumber = "";
		this.startDate = "";
		this.endDate = "";
	}

	public Integer getAddressNumber() {
		return addressNumber;
	}

	public void setAddressNumber(Integer addressNumber) {
		this.addressNumber = addressNumber;
	}

	public String getStartDate() {
		return startDate;
	}

	public void setStartDate(String startDate) {
		this.startDate = startDate;
	}

	public String getEndDate() {
		return endDate;
	}

	public void setEndDate(String endDate) {
		this.endDate = endDate;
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

	public String getPostCode() {
		return postCode;
	}

	public void setPostCode(String postCode) {
		this.postCode = postCode;
	}

	public String getTelephoneNumber() {
		return telephoneNumber;
	}

	public void setTelephoneNumber(String telephoneNumber) {
		this.telephoneNumber = telephoneNumber;
	};
}