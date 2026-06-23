package com.webmethods.caf.studentquery;

public class JaStudDetails extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.String jaStudType;

	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.jaStudType = "";
    }

	public java.lang.String getJaStudType()  {
		
		return jaStudType;
	}

	public void setJaStudType(java.lang.String jaStudType) {
		this.jaStudType = jaStudType;
	};
}