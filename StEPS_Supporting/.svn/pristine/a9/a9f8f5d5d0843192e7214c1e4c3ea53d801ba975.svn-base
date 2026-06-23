package com.webmethods.caf.studentquery;

public class JaCaseDetails extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.String jaCaseType;
	private java.lang.String totalSAASSupported;
	private java.lang.String totalNonSAASSupported;
	private java.lang.Boolean isAllRegistered;
	private com.webmethods.caf.studentquery.JaStudDetails jaStudDetails = null;
	private static final String[][] JASTUDDETAILS_PROPERTY_BINDINGS = new String[][] {
	};
	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.jaCaseType = "";
    	this.totalSAASSupported = "";
    	this.totalNonSAASSupported = "";
    	this.isAllRegistered = false;
    	this.getJaStudDetails().release();
    }
	public java.lang.String getJaCaseType() {
		return jaCaseType;
	}
	public void setJaCaseType(java.lang.String jaCaseType) {
		this.jaCaseType = jaCaseType;
	}
	public java.lang.String getTotalSAASSupported() {
		return totalSAASSupported;
	}
	public void setTotalSAASSupported(java.lang.String totalSAASSupported) {
		this.totalSAASSupported = totalSAASSupported;
	}
	public java.lang.String getTotalNonSAASSupported() {
		return totalNonSAASSupported;
	}
	public void setTotalNonSAASSupported(java.lang.String totalNonSAASSupported) {
		this.totalNonSAASSupported = totalNonSAASSupported;
	}
	public java.lang.Boolean getIsAllRegistered() {
		return isAllRegistered;
	}

	public void setIsAllRegistered(java.lang.Boolean isAllRegistered) {
		this.isAllRegistered = isAllRegistered;
	}
	public com.webmethods.caf.studentquery.JaStudDetails getJaStudDetails()  {
		if (jaStudDetails == null) {
		    jaStudDetails = (com.webmethods.caf.studentquery.JaStudDetails)resolveExpression("#{JaStudDetails}");
		}
	
	    resolveDataBinding(JASTUDDETAILS_PROPERTY_BINDINGS, jaStudDetails, "jaStudDetails", false, false);
		return jaStudDetails;
	}

}