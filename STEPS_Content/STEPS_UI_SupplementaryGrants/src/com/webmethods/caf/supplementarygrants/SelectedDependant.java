package com.webmethods.caf.supplementarygrants;

public class SelectedDependant extends
		com.webmethods.caf.faces.bean.BaseFacesSessionBean {
	private java.lang.String std_id;
	private java.lang.String forename;
	private java.lang.String surname;
	private java.lang.String relationship;
	private java.lang.String dob;
	private java.lang.String start_date;
	private java.lang.String end_date;
	private java.lang.String income;
	private java.lang.String emailAddr;
	private java.lang.String houseNoName;
	private java.lang.String addrL1;
	private java.lang.String addrL2;
	private java.lang.String addrL3;
	private java.lang.String addrL4;
	private java.lang.String postcode;

	/**
	 * Override this method to release any resources associated with this
	 * session. Please note, the FacesContext is not valid for this function
	 */
	protected void release() {
		this.setDob("");
		this.setEnd_date("");
		this.setForename("");
		this.setIncome("");
		this.setRelationship("");
		this.setStart_date("");
		this.setStd_id("");
		this.setSurname("");
		this.setIncome("");
		this.setEmailAddr("");
		this.setHouseNoName("");
		this.setAddrL1("");
		this.setAddrL2("");
		this.setAddrL3("");
		this.setAddrL4("");
		this.setPostcode("");
	}

	public java.lang.String getStd_id() {
		return std_id;
	}

	public void setStd_id(java.lang.String value) {
		this.std_id = value;
	}

	public java.lang.String getForename() {
		return forename;
	}

	public void setForename(java.lang.String value) {
		this.forename = value;
	}

	public java.lang.String getSurname() {
		return surname;
	}

	public void setSurname(java.lang.String value) {
		this.surname = value;
	}

	public java.lang.String getRelationship() {
		return relationship;
	}

	public void setRelationship(java.lang.String value) {
		this.relationship = value;
	}

	public java.lang.String getDob() {
		return dob;
	}

	public void setDob(java.lang.String value) {
		this.dob = value;
	}

	public java.lang.String getStart_date() {
		return start_date;
	}

	public void setStart_date(java.lang.String value) {
		this.start_date = value;
	}

	public java.lang.String getEnd_date() {
		return end_date;
	}

	public void setEnd_date(java.lang.String value) {
		this.end_date = value;
	}

	public java.lang.String getIncome() {
		return income;
	}

	public void setIncome(java.lang.String value) {
		this.income = value;
	}

	public java.lang.String getEmailAddr()  {
		
		return emailAddr;
	}

	public void setEmailAddr(java.lang.String value)  {
		this.emailAddr = value;
	}

	public java.lang.String getHouseNoName()  {
		
		return houseNoName;
	}

	public void setHouseNoName(java.lang.String value)  {
		this.houseNoName = value;
	}

	public java.lang.String getAddrL1()  {
		
		return addrL1;
	}

	public void setAddrL1(java.lang.String value)  {
		this.addrL1 = value;
	}

	public java.lang.String getAddrL2()  {
		
		return addrL2;
	}

	public void setAddrL2(java.lang.String value)  {
		this.addrL2 = value;
	}

	public java.lang.String getAddrL3()  {
		
		return addrL3;
	}

	public void setAddrL3(java.lang.String value)  {
		this.addrL3 = value;
	}

	public java.lang.String getAddrL4()  {
		
		return addrL4;
	}

	public void setAddrL4(java.lang.String addrL4)  {
		this.addrL4 = addrL4;
	}

	public java.lang.String getPostcode()  {
		
		return postcode;
	}

	public void setPostcode(java.lang.String value)  {
		this.postcode = value;
	};
}