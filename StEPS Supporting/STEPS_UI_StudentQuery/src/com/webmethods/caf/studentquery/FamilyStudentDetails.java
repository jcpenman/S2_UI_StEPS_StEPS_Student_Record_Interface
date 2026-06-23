/**
 * 
 */
package com.webmethods.caf.studentquery;

/**
 * @author Paddy
 *
 */
public class FamilyStudentDetails extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {
	private java.lang.String studRefNo;
	private java.lang.String forenames;
	private java.lang.String surname;
	private java.lang.String gender;
	private java.lang.String dob;
	/**
	 * Override this method to release any resources associated with this session.
	 * Please note, the FacesContext is not valid for this function 
	 */
	protected void release() {
		this.studRefNo = "";
		this.forenames = "";
		this.surname = "";
		this.gender = "";
		this.dob = "";
	}
	/**
	 * @return the studRefNo
	 */
	public java.lang.String getStudRefNo() {
		return studRefNo;
	}
	/**
	 * @param studRefNo the studRefNo to set
	 */
	public void setStudRefNo(java.lang.String studRefNo) {
		this.studRefNo = studRefNo;
	}
	/**
	 * @return the forenames
	 */
	public java.lang.String getForenames() {
		return forenames;
	}
	/**
	 * @param forenames the forenames to set
	 */
	public void setForenames(java.lang.String forenames) {
		this.forenames = forenames;
	}
	/**
	 * @return the surname
	 */
	public java.lang.String getSurname() {
		return surname;
	}
	/**
	 * @param surname the surname to set
	 */
	public void setSurname(java.lang.String surname) {
		this.surname = surname;
	}
	/**
	 * @return the gender
	 */
	public java.lang.String getGender() {
		return gender;
	}
	/**
	 * @param gender the gender to set
	 */
	public void setGender(java.lang.String gender) {
		this.gender = gender;
	}
	/**
	 * @return the dob
	 */
	public java.lang.String getDob() {
		return dob;
	}
	/**
	 * @param dob the dob to set
	 */
	public void setDob(java.lang.String dob) {
		this.dob = dob;
	};
}