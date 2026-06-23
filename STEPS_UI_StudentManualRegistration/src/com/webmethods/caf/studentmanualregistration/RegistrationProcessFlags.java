package com.webmethods.caf.studentmanualregistration;

public class RegistrationProcessFlags extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.Boolean isStudentPopulated;
	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.isStudentPopulated = false;
    }

	public java.lang.Boolean getIsStudentPopulated()  {
		
		return isStudentPopulated;
	}

	public void setIsStudentPopulated(java.lang.Boolean isStudentPopulated)  {
		this.isStudentPopulated = isStudentPopulated;
	};
}